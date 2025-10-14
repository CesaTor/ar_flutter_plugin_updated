## Why

The plugin currently targets older Flutter, Dart and platform dependency versions (Dart >=2.16, Flutter >=1.20, Android compile/target SDKs and older plugin SDKs). With newer versions of Flutter, iOS, Android and transitive package upgrades (notably `permission_handler`), consumers experience runtime failures and incompatibilities (broken builds, runtime permission behavior changes, and iOS 26 compatibility issues). We must update dependencies, platform SDK targets, and fix API-breaking changes to restore compatibility and make the plugin safe to use on modern apps.

## What changes

- Update Dart/Flutter SDK constraints and test against recent Flutter stable versions (e.g. Flutter 3.x / 4.x as applicable).
- Bump `permission_handler`, `vector_math`, `json_annotation`, and `geolocator` to compatible versions and update code for any breaking API changes.
- Update Android Gradle plugin and Kotlin versions, target SDKs (compileSdk 34 → consider 34/ or 33 depending on compatibility) and Java/Kotlin target compatibility (currently Java 17 / Kotlin 1.9.10). Ensure `minSdkVersion` remains compatible or raise with a documented rationale.
- Update iOS deployment target and address iOS 26 related permission or API changes where needed (Info.plist keys, Podspec updates and Swift API changes).
- Update platform channel usage / permissions handling code to match new `permission_handler` contract (e.g., new permission enums or iOS background permission flows).
- Tests & examples: update examples and CI to validate builds on recent Flutter SDKs and both platforms.

**BREAKING:** depending on specific API changes in updated dependencies, some Dart public APIs may need minor updates; document any breaking changes and provide migration notes.

## Impact

- Affected specs: `platform-integration` (new spec delta added), `permissions` (if exists), and `compatibility` related docs.
- Affected code: `pubspec.yaml`, `android/build.gradle`, `ios/*.podspec` and `ios/Classes/*` source files, and Dart code that uses updated package APIs (e.g., `lib/widgets/ar_view.dart` permission logic). Examples and CI configs will also be updated.
- Migration: Add clear notes in README and CHANGELOG about required minimum app Flutter/Dart versions and platform targets.

---
