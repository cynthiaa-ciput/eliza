package ai.eliza.plugins.browsersurface;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class BrowserSessionExplicitNullTest {
  @Test public void explicitNullTabIdIsNoTab() throws Exception {
    JSONObject saved = BrowserSessionRecord.normalize(new JSONObject(
        "{\"tabs\":[{\"id\":null,\"url\":\"https://example.com/\",\"title\":\"Hi\"}],"
            + "\"history\":[],\"cur\":null}"));
    assertEquals(0, saved.getJSONArray("tabs").length());
    assertEquals("", saved.getString("cur"));
  }

  @Test public void explicitNullTitleAndHistoryEntryAreAbsent() throws Exception {
    JSONObject saved = BrowserSessionRecord.normalize(new JSONObject(
        "{\"tabs\":[{\"id\":\"t1\",\"url\":\"https://example.com/\",\"title\":null}],"
            + "\"history\":[null,\"https://example.com/\"],\"cur\":\"t1\"}"));
    assertEquals("", saved.getJSONArray("tabs").getJSONObject(0).getString("title"));
    assertEquals(1, saved.getJSONArray("history").length());
    assertEquals("t1", saved.getString("cur"));
  }
}
