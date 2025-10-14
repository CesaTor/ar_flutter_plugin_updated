# Project Context

## Purpose

- Provide a Flutter plugin that exposes AR functionality (ARCore on Android and ARKit on iOS) to Flutter apps.
- Support placing, transforming and sharing 3D content (GLTF/GLB) in the real world using anchors and nodes.
- Maintain and modernize the original ar_flutter_plugin codebase, migrate Android from Sceneform to sceneview_android and keep compatibility with Flutter and tooling used by FlutterFlow.
- Offer example apps (in `examples/`) and utilities for common AR workflows such as cloud anchors, model management, screenshots and object gestures.

## Tech Stack

- Flutter / Dart (plugin package: `ar_flutter_plugin_2`)
- Android native: Kotlin (Kotlin JVM target 17), Gradle plugin 8.3.2, sceneview_android (`io.github.sceneview:arsceneview`), AndroidX
- iOS native: Swift and Objective-C bridging (plugin files in `ios/Classes/`)
- Dart packages: `permission_handler`, `vector_math`, `json_annotation`, `geolocator` (see `pubspec.yaml`)
- Platform channels: MethodChannel/PlatformView (AndroidView / UiKitView) for UI and method calls
- 3D formats: GLTF/GLB for models and animations

## Project Conventions

### Code Style

- Dart code should follow `dart format` (a.k.a `dartfmt`) and the Effective Dart style guide.
- Prefer descriptive public API names (e.g. `ARSessionManager`, `ARObjectManager`).
- Keep platform channel method names stable and documented; the codebase uses channels/view types such as `ar_flutter_plugin_2` and `arsession_<id>`.
- Null-safety: code targets Dart >=2.16 with sound null-safety. Prefer non-nullable types and use `?`/`late` intentionally.
- Kotlin/Swift code should follow idiomatic platform conventions. Android code targets Java 17 compatibility and Kotlin 1.9.x.
- Avoid committing large binary assets; place small example models under `android/src/main/assets/` or `assets/` and reference them from examples and README.

### Naming Conventions

- Dart package name: `ar_flutter_plugin_2` (see `pubspec.yaml`).
- Android package: `com.uhg0.ar_flutter_plugin_2`.
- Platform channels and platform view types use `ar_flutter_plugin_2` and `arsession_<id>`.
- Filenames: snake_case for Dart files; types: PascalCase for classes; variables and parameters: camelCase.

### Architecture Patterns

- Plugin-style (Flutter plugin):
  - `lib/` contains Dart API surface, widgets and managers.
  - `lib/widgets/ar_view.dart` exposes the `ARView` widget and platform view creation.
  - `lib/managers/` implements manager wrappers over MethodChannel (session, object, anchor, location).
  - `lib/models/` and `lib/datatypes/` contain DTOs and enums.
  - Platform code in `android/` and `ios/` implements native AR runtime and rendering.
- Keep managers thin: they forward to platform channels and translate events to Dart-friendly types.
- Use PlatformView (`AndroidView` / `UiKitView`) to host native AR scenes. Use a consistent viewType string `ar_flutter_plugin_2`.

### API Contract (short)

- Inputs: UI actions (taps, gestures), manager method calls (init, addNode, removeNode, snapshot).
- Outputs: platform events delivered via MethodChannel handlers (onPlaneOrPointTap, onPlaneDetected, onError), and return values for queries (poses, snapshots).
- Data shapes: poses are exchanged as serialized Matrix4 arrays and converted with `vector_math` MatrixConverter utilities; nodes/anchors use simple JSON maps (see `lib/models/`).
- Error modes: platform failures are returned via `onError` handler or channel method exceptions; managers surface null on failure for query methods.

### Edge cases to keep in mind

- Missing camera permissions or permanently denied permissions (UI shows prompts or opens settings).
- Unsupported device (no ARCore/ARKit) — platform should surface errors via `onError`.
- Large or malformed GLB/GLTF models — may cause rendering issues or OOM.
- Null or empty anchor names when resolving poses — managers validate and return null or exceptions.

## Testing Strategy

- Unit tests: use `flutter_test` for pure Dart logic (converters, JSON (de)serialization, small helpers). Mock MethodChannel to unit test manager behavior.
- Widget tests: for UI that doesn't require platform views (permission prompts, buttons).
- Manual/integration tests: AR features must be validated on real devices with ARCore/ARKit. The `examples/` directory contains runnable example apps for manual verification.
- CI: run `flutter analyze`, `dart format` checks and unit tests. Skip device tests unless using device farm with AR support.

## Git Workflow

- Branching: `main` for releases; feature branches `feat/<desc>`, fixes `fix/<desc>`, docs `docs/<desc>`.
- Pull Requests: describe changes, platforms tested, and include example usage if applicable.
- Commit messages: use concise imperative messages; optionally use Conventional Commits to automate changelogs.

## Domain Context

- AR concepts used by the plugin:
  - Anchor: stable world-space location to which virtual content attaches.
  - Node: scene graph object (transform + optional model/geometry).
  - Hit test: raycast from screen point into the AR scene returning planes or feature points.
  - Plane detection: configured by `PlaneDetectionConfig` (none, horizontal, vertical, both).
  - Cloud Anchors: use Google Cloud Anchor Service + Firebase for sharing anchors across devices (see `cloudAnchorSetup.md`).
- Coordinate system: right-handed, meters; poses exchanged as Matrix4 and handled via `vector_math`.
- Recommended asset formats: GLTF/GLB for animated models and compact textures for mobile performance.

## Important Constraints

- Android: minSdkVersion 28, compileSdk 34, Kotlin JVM target 17 (see `android/build.gradle`). Device must support ARCore for most features.
- iOS: ARKit-compatible device and `NSCameraUsageDescription` in `Info.plist` to avoid crashes (see `README.md`).
- Flutter & Dart: declared environment targets in `pubspec.yaml` (Dart >=2.16, Flutter >=1.20). Verify compatibility when upgrading.
- Permissions: camera permission is required; `permission_handler` is used for runtime permission requests.
- Performance: AR rendering and animated models use non-trivial memory/CPU; optimize models and textures for mobile.

## External Dependencies

- Dart / Flutter packages (see `pubspec.yaml`):
  - `permission_handler` — permission management
  - `vector_math` — math primitives and Matrix4 utilities
  - `json_annotation` — (de)serialization helpers
  - `geolocator` — used by `ARLocationManager`
- Android libraries (see `android/build.gradle`):
  - `io.github.sceneview:arsceneview` — scene rendering & animation on Android
  - `androidx.constraintlayout:constraintlayout`
- Cloud services used by examples:
  - Google Cloud Anchors and Firebase (configuration steps in `cloudAnchorSetup.md`)

---

Notes / Next steps you might consider:

- Add a CONTRIBUTING.md with checkout, build and test instructions for new contributors.
- Add CI config to run `flutter analyze`, `dart format --set-exit-if-changed`, and unit tests.
- Add unit tests that mock platform channels for `ARSessionManager` and `ARObjectManager`.
