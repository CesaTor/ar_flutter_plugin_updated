import 'package:flutter/services.dart';
import 'package:flutter_test/flutter_test.dart';

// ...existing code...
void main() {
  TestWidgetsFlutterBinding.ensureInitialized();

  const MethodChannel sessionChannel = MethodChannel('arsession_0');

  setUp(() {
    TestDefaultBinaryMessengerBinding.instance.defaultBinaryMessenger
        .setMockMethodCallHandler(sessionChannel,
            (MethodCall methodCall) async {
      if (methodCall.method == 'getCameraPose') {
        // Return identity matrix as a List<double> (16 elements)
        return List<double>.from(Matrix4.identity().storage);
      }
      return null;
    });
  });

  tearDown(() {
    TestDefaultBinaryMessengerBinding.instance.defaultBinaryMessenger
        .setMockMethodCallHandler(sessionChannel, null);
  });

  test('getCameraPose returns 16-element identity matrix list', () async {
    final result =
        await sessionChannel.invokeMethod<List<dynamic>>('getCameraPose', {});
    expect(result, isNotNull);
    expect(result!.length, 16);
    // Identity matrix has 1.0 at indices 0,5,10,15
    expect(result[0], 1.0);
    expect(result[5], 1.0);
    expect(result[10], 1.0);
    expect(result[15], 1.0);
  });
}
