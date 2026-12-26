package ai.eliza.plugins.passwords;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class PasswordEditorEntryTextExplicitNullTest {
  @Test public void explicitNullEntryTextIsMissing() throws Exception {
    try {
      PasswordEditor.entryText(new JSONObject("{\"username\":null}"), "username");
      throw new AssertionError("explicit null was accepted");
    } catch (org.json.JSONException expected) {
    }
    try {
      PasswordEditor.entryText(new JSONObject("{\"label\":null}"), "label");
      throw new AssertionError("explicit null was accepted");
    } catch (org.json.JSONException expected) {
    }
    try {
      PasswordEditor.entryText(new JSONObject("{}"), "username");
      throw new AssertionError("explicit null was accepted");
    } catch (org.json.JSONException expected) {
    }
    assertEquals("han", PasswordEditor.entryText(
        new JSONObject("{\"username\":\"han\"}"), "username"));
  }
}
