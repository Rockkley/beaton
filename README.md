# BeatOn

BeatOn is an Android drum-machine application.

## Project

- Android application ID: `com.evg.beatlab`
- Version: `3.4` (versionCode `9`)
- Minimum Android version: API 23
- Compile / target SDK: 36
- Language: Java
- Build system: Gradle 8.13 / Android Gradle Plugin 8.13.2
- Audio engine and sample assets are part of the Android app.

## Build

Requirements: JDK 17 and Android SDK Platform 36.

```bash
gradle assembleDebug
```

The debug APK is generated at:

`app/build/outputs/apk/debug/app-debug.apk`

## Release signing

Copy `keystore.properties.example` to `keystore.properties`, fill in the signing values, and place the keystore at the configured path. The real properties file and keystore are excluded by `.gitignore`; never commit signing credentials.

## Continuous integration

The GitHub Actions workflow in `.github/workflows/android-build.yml` builds the debug APK on pushes to `main` and on pull requests.

## Package layout

- `app/src/main/java/com/evg/beatlab/` — application and audio-engine source
- `app/src/main/res/` — Android resources and bundled sample assets
- `tools/` — audio, graphics, localization, and JVM test utilities
