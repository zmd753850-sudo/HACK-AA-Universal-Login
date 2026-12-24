# HACK A.A Universal Login Library — starter source

Reusable Android Java library source for apps you own or are authorized to modify.

## Security
This starter deliberately does not access Realtime Database directly. Implement `LicenseVerifier` using a trusted HTTPS backend (such as a Firebase Cloud Function). The server must check `/keys/{key}`, expiry, disabled status and device binding. Keep Firebase Admin SDK service-account credentials on the server only. Never make `/keys` publicly writable. The current browser-side SHA-256 writer is not proof of compatibility with another verifier.

## Build
Open this folder in Android Studio, sync Gradle, then run:
`./gradlew :hacklogin:assembleRelease`
The AAR will be at `hacklogin/build/outputs/aar/hacklogin-release.aar`.

## Integrate into an app you own
Put the generated AAR in the app's `libs` folder and add:
`implementation(files("libs/hacklogin-release.aar"))`

Call from an Activity:
```java
HackLogin.show(this, licenseVerifier, new LoginListener() {
 @Override public void onActivated(String key) { /* continue to app home */ }
 @Override public void onCancelled() { /* handle cancellation */ }
});
```
Implement `LicenseVerifier` with an asynchronous HTTPS request to your trusted verification backend.

Different apps may require different integration points and dependency adjustments. This library does not inject into arbitrary third-party games or bypass their access controls.
