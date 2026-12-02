# mParticle Airship 21 kit for Android

Add `com.mparticle:urbanairship-21` at the published mParticle Android SDK release version.
Remove any older mParticle Airship kit dependency from the same app.
This kit supports Airship 21.x, starting at 21.0.0. It requires Android 8 (API 26)
or later, compile SDK 36 or later, Kotlin 2.2.20 or later, and JDK 17.

To test a released mParticle SDK version, run the following from the repository root
with `MPARTICLE_VERSION` set to that version:

```bash
./gradlew -p kits/urbanairship/urbanairship-21 -PVERSION="$MPARTICLE_VERSION" lintRelease testRelease
```

Enable [the Airship integration](https://docs.mparticle.com/integrations/airship/event/)
and verify that `Urban Airship detected` appears in Logcat. For apps using push,
verify that the device registers and that a test notification arrives and opens normally.
