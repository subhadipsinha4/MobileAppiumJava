# Mobile Appium Java (Gradle) – Android

Appium 2.x + Java 8 + Gradle. Android only.

## Run

Pass device and app from the command line:

```bash
./gradlew runTests -Dplatform=android -DdeviceName="emulator-5554" -DappPath=apk/App1.apk
```

**Optional:** `-DplatformVersion=...`, `-DappiumUrl=http://127.0.0.1:4723`. If you omit `-DdeviceName`, default is `Android Emulator`.

Start Appium first: `appium`

./gradlew clean build -Dgroups=smoke -DdeviceName=emulator-5554 -DplatformVersion=16

## Structure

- `src/main/java/utils/` – helpers  
- `src/main/java/screens/android/` – page objects  
- `src/test/java/base/TestBase.java` – Android driver setup  
- `src/test/java/tests/android/` – tests extend TestBase, use `driver`
