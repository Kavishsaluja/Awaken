#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
sdk="${ANDROID_SDK_ROOT:-/tmp/android-sdk}"
bt="$sdk/build-tools/35.0.0"
jar="$sdk/platforms/android-35/android.jar"
mkdir -p build out
work="$(mktemp -d build/package-XXXXXX)"
trap 'rm -r -- "$work"' EXIT
mkdir -p "$work/classes" "$work/dex" "$work/res"
"$bt/aapt2" compile --dir app/src/main/res -o "$work/res.zip"
"$bt/aapt2" link -o "$work/unsigned.apk" -I "$jar" --manifest app/src/main/AndroidManifest.xml -A app/src/main/assets --java "$work/res" -0 tflite -0 task -0 mp4 "$work/res.zip"
extra_cp=$(find third_party/mediapipe/lib -name '*.jar' -printf '%p:')
find app/src/main/java "$work/res" -name '*.java' -print > "$work/sources.txt"
java com.sun.tools.javac.Main --release 8 -classpath "$jar:third_party/litert/litert.jar:third_party/litert/litert-api.jar:$extra_cp" -d "$work/classes" @"$work/sources.txt"
java sun.tools.jar.Main --create --file build/app-classes.jar -C "$work/classes" .
find "$work/classes" -name '*.class' -print > "$work/classes.txt"
"$bt/d8" --lib "$jar" --min-api 26 --output "$work/dex" @"$work/classes.txt" third_party/litert/litert.jar third_party/litert/litert-api.jar third_party/mediapipe/lib/*.jar
(cd "$work/dex" && zip -q ../unsigned.apk classes*.dex)
mkdir -p "$work/native/lib"
# Package only Android shared libraries, excluding incomplete transfer/staging files.
for native_root in third_party/litert/jni third_party/mediapipe/jni; do
 for abi in armeabi-v7a arm64-v8a x86 x86_64; do
  mkdir -p "$work/native/lib/$abi"
  cp "$native_root/$abi/"*.so "$work/native/lib/$abi/"
 done
done
(cd "$work/native" && zip -q -r ../unsigned.apk lib)
"$bt/zipalign" -f -P 16 4 "$work/unsigned.apk" "$work/aligned.apk"
keystore="${AWAKEN_KEYSTORE:-build/local-signing.jks}"
key_alias="${AWAKEN_KEY_ALIAS:-awaken}"
store_pass="${AWAKEN_STORE_PASS:-android}"
key_pass="${AWAKEN_KEY_PASS:-android}"
if [ -z "${AWAKEN_KEYSTORE:-}" ] && [ ! -f "$keystore" ] && [ -f signing/awaken-local.jks ]; then
 cp signing/awaken-local.jks "$keystore"
fi
if [ ! -f "$keystore" ]; then
 keytool -genkeypair -keystore "$keystore" -alias "$key_alias" -keyalg RSA -keysize 2048 -validity 10000 -storepass "$store_pass" -keypass "$key_pass" -dname 'CN=Awaken Local Build,O=Awaken,C=IN' >/dev/null 2>&1
fi
"$bt/apksigner" sign --v1-signing-enabled true --v2-signing-enabled true --v3-signing-enabled true --v4-signing-enabled false --ks "$keystore" --ks-key-alias "$key_alias" --ks-pass "pass:$store_pass" --key-pass "pass:$key_pass" --out "$work/signed.apk" "$work/aligned.apk"
mv -f -- "$work/signed.apk" out/Awaken.apk
"$bt/zipalign" -c 4 out/Awaken.apk
"$bt/apksigner" verify --verbose --min-sdk-version 23 --print-certs out/Awaken.apk
"$bt/aapt" dump badging out/Awaken.apk > "$work/badging.txt"
head -8 "$work/badging.txt"
