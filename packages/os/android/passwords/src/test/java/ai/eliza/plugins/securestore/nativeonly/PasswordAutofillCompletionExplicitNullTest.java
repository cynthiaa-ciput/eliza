package ai.eliza.plugins.securestore.nativeonly;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class PasswordAutofillCompletionExplicitNullTest {
  @Test public void explicitNullCredentialIsMissing() throws Exception {
    try {
      PasswordAutofillCompletion.credentialText(new JSONObject("{\"username\":null}"), "username");
      throw new AssertionError("explicit null was accepted");
    } catch (org.json.JSONException expected) {
    }
    try {
      PasswordAutofillCompletion.credentialText(new JSONObject("{\"password\":null}"), "password");
      throw new AssertionError("explicit null was accepted");
    } catch (org.json.JSONException expected) {
    }
    try {
      PasswordAutofillCompletion.credentialText(new JSONObject("{}"), "password");
      throw new AssertionError("explicit null was accepted");
    } catch (org.json.JSONException expected) {
    }
    assertEquals("han", PasswordAutofillCompletion.credentialText(
        new JSONObject("{\"username\":\"han\"}"), "username"));
  }
}
