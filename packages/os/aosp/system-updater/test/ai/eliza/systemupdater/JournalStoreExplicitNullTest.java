package ai.eliza.systemupdater;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class JournalStoreExplicitNullTest {
  @Test public void explicitNullJournalTextIsCorrupt() throws Exception {
    try {
      JournalStore.text(new JSONObject("{\"source\":null}"), "source");
      throw new AssertionError("explicit null was accepted");
    } catch (org.json.JSONException expected) {
    }
    try {
      JournalStore.text(new JSONObject("{}"), "source");
      throw new AssertionError("explicit null was accepted");
    } catch (org.json.JSONException expected) {
    }
    assertEquals("build1", JournalStore.text(
        new JSONObject("{\"source\":\"build1\"}"), "source"));
  }
}
