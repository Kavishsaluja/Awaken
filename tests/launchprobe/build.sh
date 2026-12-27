#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/../.."
sdk="${ANDROID_SDK_ROOT:-/tmp/android-sdk}";bt="$sdk/build-tools/35.0.0";jar="$sdk/platforms/android-35/android.jar"
mkdir -p build/probe/classes build/probe/dex
java com.sun.tools.javac.Main --release 8 -cp "$jar" -d build/probe/classes tests/launchprobe/*.java
find build/probe/classes -name '*.class' > build/probe/classes.txt
"$bt/d8" --lib "$jar" --min-api 26 --output build/probe/dex @build/probe/classes.txt
"$bt/aapt2" link -o build/probe/raw.apk -I "$jar" --manifest tests/launchprobe/AndroidManifest.xml
(cd build/probe/dex && zip -q ../raw.apk classes.dex)
"$bt/zipalign" -f 4 build/probe/raw.apk build/probe/aligned.apk
"$bt/apksigner" sign --ks build/local-signing.jks --ks-key-alias awaken --ks-pass pass:android --key-pass pass:android --out build/probe/probe.apk.tmp build/probe/aligned.apk

python3 - <<'PY_END'
from pathlib import Path
Path('build/probe/probe.apk.tmp').replace('build/probe/probe.apk')
PY_END
