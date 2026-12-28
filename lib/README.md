# android-foundation
This repository is managed by Terraform!

## Local verification

Use JDK 17, Android SDK Platform 37.1 (`platforms;android-37.1`) and
Build Tools 36.0.0. Set `ANDROID_HOME` to the SDK directory. The Compose
libraries require the minor platform release, while the app and library
still support devices running API 26 and later.

From the repository root, run the following checks with the Gradle wrapper.

```sh
./gradlew --warning-mode all lintDebug test :lib:assembleRelease :app:assembleDebug :app:assembleRelease
```

## Reading fragment arguments

Kotlin callers can use `fragment.requireParcelable<Intent>("route")`.
When the argument type is a generic parameter, pass its class to
`fragment.requireParcelable("route", type)`. Java callers can use
`FragmentUtilsKt.requireParcelable(fragment, "route", Intent.class)`.
The original two-argument JVM method remains available to compiled clients.
