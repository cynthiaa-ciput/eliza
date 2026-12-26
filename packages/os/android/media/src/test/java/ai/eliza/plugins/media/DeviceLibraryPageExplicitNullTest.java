package ai.eliza.plugins.media;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class DeviceLibraryPageExplicitNullTest {
  @Test public void explicitNullPageFieldsTakeFallbacks() throws Exception {
    JSONObject data = new JSONObject("{\"before\":null,\"query\":null,\"kind\":null}");
    assertEquals("", DeviceLibraryPlugin.pageText(data, "before", ""));
    assertEquals("", DeviceLibraryPlugin.pageText(data, "query", ""));
    assertEquals("all", DeviceLibraryPlugin.pageText(data, "kind", "all"));
    assertEquals("all", DeviceLibraryPlugin.pageText(new JSONObject("{}"), "kind", "all"));
    assertEquals("null", DeviceLibraryPlugin.pageText(
        new JSONObject("{\"query\":\"null\"}"), "query", ""));
    assertEquals("video", DeviceLibraryPlugin.pageText(
        new JSONObject("{\"kind\":\"video\"}"), "kind", "all"));
  }
}
