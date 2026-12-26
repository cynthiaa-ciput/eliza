package ai.eliza.plugins.browsersurface;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;

public class BrowserDownloadsExplicitNullTest {
  @Test public void explicitNullSavedFieldsAreAbsent() throws Exception {
    JSONObject item = new JSONObject("{\"name\":null,\"origin\":null,\"uri\":null}");
    assertEquals("", BrowserDownloads.text(item, "name", ""));
    assertEquals("", BrowserDownloads.text(item, "origin", ""));
    assertNull(BrowserDownloads.text(item, "uri", null));
    JSONObject real = new JSONObject("{\"name\":\"a.pdf\",\"uri\":\"content://x\"}");
    assertEquals("a.pdf", BrowserDownloads.text(real, "name", ""));
    assertEquals("content://x", BrowserDownloads.text(real, "uri", null));
    assertEquals("", BrowserDownloads.text(new JSONObject("{}"), "name", ""));
  }
}
