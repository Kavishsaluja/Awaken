#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/../.."
sdk="${ANDROID_SDK_ROOT:-/tmp/android-sdk}";bt="$sdk/build-tools/35.0.0";jar="$sdk/platforms/android-35/android.jar"
mkdir -p build/leisure/classes build/leisure/dex
java com.sun.tools.javac.Main --release 8 -cp "$jar" -d build/leisure/classes tests/leisure/*.java
find build/leisure/classes -name '*.class' > build/leisure/classes.txt
"$bt/d8" --lib "$jar" --min-api 26 --output build/leisure/dex @build/leisure/classes.txt
"$bt/aapt2" link -o build/leisure/raw.apk -I "$jar" --manifest tests/leisure/AndroidManifest.xml
(cd build/leisure/dex && zip -q ../raw.apk classes.dex)
"$bt/zipalign" -f 4 build/leisure/raw.apk build/leisure/aligned.apk
"$bt/apksigner" sign --ks build/local-signing.jks --ks-key-alias awaken --ks-pass pass:android --key-pass pass:android --out build/leisure/leisure.apk build/leisure/aligned.apk
