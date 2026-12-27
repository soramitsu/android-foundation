# android-foundation
This repository is managed by Terraform!

## Local verification

Use JDK 17, Android SDK Platform 37.1 (`platforms;android-37.1`) and
Build Tools 36.0.0. Set `ANDROID_HOME` to the SDK directory. The Compose
libraries require the minor platform release, while the app and library
still support devices running API 26 and later.

From the repository root, run the following checks with the Gradle wrapper.

```sh
./gradlew lintDebug test :lib:assembleRelease :app:assembleDebug :app:assembleRelease
```
