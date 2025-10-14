## 1. Implementation

- [x] 1.1 Update `pubspec.yaml` to allow a modern Flutter SDK range and bump plugin dependencies (`permission_handler`, `vector_math`, `json_annotation`, `geolocator`).
  - NOTE: `pubspec.yaml` updated to `sdk: ">=2.19.0 <4.0.0"`, `flutter: ">=3.32.0 <4.0.0"` and direct deps pinned to resolvable recent versions. `flutter pub get` and `flutter pub upgrade` were run successfully.
- [x] 1.2 Update `android/build.gradle`: align Gradle plugin, Kotlin, compileSdk/targetSdk and Java compatibility as required.
  - NOTE: `minSdkVersion` raised to 29; buildscript already used Gradle plugin `8.3.2` and Kotlin `1.9.10` (kept as-is). compileSdk/targetSdk remain 34.
- [x] 1.3 Update iOS Podspec / deployment target, add Info.plist guidance for new iOS versions, and fix Swift/ObjC bridging issues.
  - NOTE: Podspec `s.platform` raised to `14.0`. README guidance for Info.plist is present in `README.md` (camera usage). No Swift bridging code changes were required during this pass.
- [x] 1.4 Audit Dart code for API changes (permission handling, JSON annotations, Matrix/maths conversions) and update call sites.
  - NOTE: Permission handling in `lib/widgets/ar_view.dart` was reviewed and found compatible with `permission_handler` 12.x; no runtime API adjustments were required for camera permission requests. JSON/Matrix converters remained compatible.
- [ ] 1.5 Run and fix example app builds on Android and iOS simulator/device (manual verification for AR features).
  - NOTE: Examples import additional packages (Firebase, FlutterFlow helper files) and require their own `pubspec.yaml` or additional dependency installs to build; left as a manual step.
- [x] 1.6 Add/Update unit tests to mock MethodChannel for any changed manager behavior.
  - NOTE: Added `test/ar_session_manager_test.dart` and migrated test mocks to the newer `TestDefaultBinaryMessengerBinding` API. `flutter test` passed locally.
- [ ] 1.7 Update README.md and CHANGELOG.md with compatibility notes and migration guidance.
- [ ] 1.8 Create CI workflow (GitHub Actions) to run `flutter analyze`, `dart format --set-exit-if-changed`, and unit tests on the target Flutter versions.

## 2. Validation

- [x] 2.1 Confirm `flutter pub get` succeeds with new SDK constraints.
  - NOTE: `flutter pub get` and `flutter pub upgrade` completed; dependency resolution required keeping `vector_math` at `^2.1.4` due to `flutter_test` pinning.
- [ ] 2.2 Verify Android build (`./gradlew assemble`) succeeds locally or in CI.
- [ ] 2.3 Verify iOS pod install and build succeed on a macOS runner / local machine.
- [ ] 2.4 Manual smoke test of AR flow on a physical ARCore/ARKit device (place object, snapshot, cloud anchor upload/download).

## 3. Documentation & Release

- [ ] 3.1 Add migration notes to README and `openspec/changes/.../proposal.md`.
- [ ] 3.2 Prepare release notes and bump plugin version.
- [ ] 3.3 After merge, archive the change under `openspec/changes/archive/YYYY-MM-DD-update-dependencies-for-new-flutter-and-platforms`.
