# Kotlin Android MVVM Template

[![Android CI](https://github.com/ThanhNg224/kotlin-android-mvvm-template/actions/workflows/build_apk.yml/badge.svg?branch=main)](https://github.com/ThanhNg224/kotlin-android-mvvm-template/actions/workflows/build_apk.yml)
[![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)

A single-module Android starter for Jetpack Compose, MVVM, and Hilt. The Home screen loads a sample product with Retrofit and Kotlin serialization. The other tabs are UI examples, not a full commerce app.

## Quick Start

Install JDK 17 and Android SDK Platform 37.1 (Android Studio SDK Manager or `sdkmanager "platforms;android-37.1"`). The app targets Android API 36 and runs on API 24 and newer.

```bash
git clone https://github.com/ThanhNg224/kotlin-android-mvvm-template.git
cd kotlin-android-mvvm-template
./gradlew detekt test assembleDebug
```

Open the project in Android Studio and run the `app` configuration. The sample uses DummyJSON by default and needs a network connection to load the product. For a derived app, change the namespace and application ID, define `BASE_URL` in `local.properties`, and replace the endpoint and response model.

## How the code is organized

- `presentation/`: Compose screens, navigation, and the ViewModel. The UI observes state only while its lifecycle is active.
- `repository/`: A repository interface and implementation that map service results to UI state without consuming coroutine cancellation.
- `di/`, `network/`, and `model/`: Hilt bindings, Retrofit contracts, and serializable response models.
- [Version catalog](gradle/libs.versions.toml): Android build tools and dependencies. The Gradle wrapper pins the Gradle version.

## What CI checks

[GitHub Actions](.github/workflows/build_apk.yml) runs Detekt, offline JVM tests, and debug and unsigned release APK builds on pull requests to `main` and pushes to `main`. The repository tests use a fake service to verify success, failure, and cancellation. CI does not connect to the sample backend, run physical-device tests, sign APKs, or publish releases.

## License

[MIT](LICENSE). Based on the [original Kotlin Android MVVM template](https://github.com/its-me-debk007/kotlin-android-mvvm-template).
