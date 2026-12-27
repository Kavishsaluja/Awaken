#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/../.."
sdk="${ANDROID_SDK_ROOT:-/tmp/android-sdk}"
bt="$sdk/build-tools/35.0.0"
jar="$sdk/platforms/android-35/android.jar"
mkdir -p build/instrumentation
work="$(mktemp -d build/test-package-XXXXXX)"
trap 'rm -r -- "$work"' EXIT
mkdir -p "$work/classes" "$work/dex"
java com.sun.tools.javac.Main --release 8 -cp "$jar:build/app-classes.jar" -d "$work/classes" tests/android/src/app/awaken/tests/*.java
find "$work/classes" -name '*.class' > "$work/classes.txt"
"$bt/d8" --lib "$jar" --classpath build/app-classes.jar --min-api 26 --output "$work/dex" @"$work/classes.txt"
"$bt/aapt2" link -o "$work/test-unsigned.apk" -I "$jar" --manifest tests/android/AndroidManifest.xml -A tests/android/assets
(cd "$work/dex" && zip -q ../test-unsigned.apk classes.dex)
"$bt/zipalign" -f 4 "$work/test-unsigned.apk" "$work/test-aligned.apk"
"$bt/apksigner" sign --ks build/local-signing.jks --ks-key-alias awaken --ks-pass pass:android --key-pass pass:android --out "$work/tests.apk" "$work/test-aligned.apk"
mv -f -- "$work/tests.apk" build/instrumentation/tests.apk
