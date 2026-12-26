package ai.eliza.plugins.media;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class OwnedCapturesSavedIdExplicitNullTest {
  @Test public void explicitNullSavedIdIsMissing() throws Exception {
    try {
      OwnedCaptures.savedId(new JSONObject("{\"status\":\"saved\",\"id\":null}"));
      throw new AssertionError("explicit null was accepted");
    } catch (org.json.JSONException expected) {
    }
    try {
      OwnedCaptures.savedId(new JSONObject("{\"status\":\"saved\"}"));
      throw new AssertionError("explicit null was accepted");
    } catch (org.json.JSONException expected) {
    }
    assertEquals("42", OwnedCaptures.savedId(
        new JSONObject("{\"status\":\"saved\",\"id\":\"42\"}")));
  }
}
