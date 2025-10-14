## MODIFIED Requirements

### Requirement: Platform SDK and dependency compatibility

The plugin SHALL support (and be tested against) recent stable Flutter SDKs and matching Dart versions. The project MUST update its `pubspec.yaml`, Android Gradle, Kotlin and iOS Podspec to compile against modern platform SDKs and dependency versions so that consumers using up-to-date Flutter and platform toolchains can integrate the plugin without runtime failures.

#### Scenario: Developer upgrades their app to a modern Flutter version

- **WHEN** a consumer upgrades their app Flutter SDK to a supported modern version and uses the updated plugin release
- **THEN** the app SHALL build successfully (Android and iOS) and runtime AR features SHALL function on supported devices

#### Scenario: Permission package API changes

- **WHEN** the plugin updates `permission_handler` to a new major version that changed APIs
- **THEN** the plugin SHALL update its permission request and status handling code (Dart and any necessary iOS/Android platform glue) so that permission prompts and flows behave correctly (including permanentlyDenied / restricted semantics)

#### Scenario: Android compile / runtime compatibility

- **WHEN** Android compileSdk/targetSdk and Gradle plugin are updated
- **THEN** the plugin SHALL continue to produce a compatible AAR that plugin consumers can use; any changes to `minSdkVersion` or breaking runtime behavior MUST be documented and justified in the proposal and CHANGELOG

#### Scenario: iOS deployment target and permission changes

- **WHEN** iOS platform or Pod dependencies change and require a different deployment target or updated Info.plist keys
- **THEN** the plugin SHALL document the new minimum iOS deployment target and required Info.plist keys (e.g., camera usage strings) and ensure example apps include correct values

## ADDED Requirements

### Requirement: CI validation for dependency updates

The project SHALL add CI checks that run `flutter analyze`, `dart format --set-exit-if-changed`, and unit tests for the supported Flutter SDK matrix.

#### Scenario: Pull request updates dependencies

- **WHEN** a contributor opens a PR that updates dependencies or platform targets
- **THEN** CI SHALL run analysis and tests on the configured Flutter SDK versions and fail the PR if formatting or analyzer warnings are present
