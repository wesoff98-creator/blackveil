# Building BlackVeil from this branch

This branch is the exact source the APKs were built from: DrKLO/Telegram at commit
`4a0740dc2a41e53bbb563eee9dafdcf3999bb8d7` with `blackveil.patch` applied (the patch is in
this branch too, as `blackveil.patch`), the BlackVeil flags set to the "all on" variant,
and `com.blackveil.messenger` added to both google-services.json files.

## Toolchain
- JDK 17
- Android SDK platform android-36
- build-tools 36.0.0
- NDK 27.2.12479018
- CMake 3.22.1
- Gradle 9.9.2 (the wrapper fetches it)

## Steps
    git clone --recursive <this repo> blackveil && cd blackveil
    echo "sdk.dir=$ANDROID_HOME" > local.properties
    ./gradlew :TMessagesProj_AppStandalone:assembleAfatStandalone

The APK lands in `TMessagesProj_AppStandalone/build/outputs/apk/`.

## Signing
No separate keystore is needed. The release signing config points at
`TMessagesProj/config/release.keystore`, which is committed, with the passwords in
`gradle.properties` (`RELEASE_STORE_PASSWORD`, `RELEASE_KEY_ALIAS`, `RELEASE_KEY_PASSWORD`,
all `android`). That is Telegram's public test key, which is why every build has the same
certificate. For a build you would distribute, replace that keystore with your own.

## api_id / api_hash
The build does not carry them in this branch. Put yours into
`TMessagesProj/src/main/java/org/telegram/messenger/BuildVars.java`
(`APP_ID` and `APP_HASH`) before building, or the app will not talk to Telegram.

## Flags
`TMessagesProj/src/main/java/org/telegram/messenger/BlackVeil.java` holds the switches:
ghostMode, antiDelete, noSponsored, freeScreenshots, noScreenshotNotice, keepExpiringMedia,
premiumUnlock. All are `true` in this branch.
