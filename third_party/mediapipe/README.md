# Bundled MediaPipe 0.10.32

Contains local Java and native dependencies, not Maven downloads at build or runtime. Upstream Maven provenance is in dependencies.json; patched production bytes are hashed in bundled-sha256.json. Dependencies.json retains the original resolution record, including DataTransport artifacts that were inspected and excluded from lib/.

The upstream statistics factory and protobuf logger were removed from tasks-core.jar. The replacement factory is maintained as source in app/src/main/java/com/google/mediapipe/tasks/core/logging and returns a no-op logger. No transport library, service, receiver or network permission is added. Inference code is unchanged. See the bundled notices.

The 0.10.32 native library imports aligned_alloc@LIBC_P. Awaken loads it only on Android 9 / API 28 or newer. Android 8 uses the separately bundled MoveNet/LiteRT compatibility path. All four ABIs are included; ARM64 LOAD segments have 16 KB alignment.
