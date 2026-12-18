# BlackVeil

Build repo for the BlackVeil messenger APK.

- `blackveil.patch` - every change against DrKLO/Telegram @ 4a0740dc2a41e53bbb563eee9dafdcf3999bb8d7
- `.github/workflows/build.yml` - clones the pinned commit, applies the patch, builds the standalone APK

Run the workflow from the Actions tab (workflow_dispatch). The APK lands in the `BlackVeil-APK` artifact.
