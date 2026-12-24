package com.hackaa.login;
public interface LicenseVerifier {
 interface Callback { void onResult(boolean valid, String message); }
 void verify(String licenseKey, Callback callback);
}
