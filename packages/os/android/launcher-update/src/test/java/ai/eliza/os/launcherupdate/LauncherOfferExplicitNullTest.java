package ai.eliza.os.launcherupdate;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;

public class LauncherOfferExplicitNullTest {
  @Test public void explicitNullOfferTextIsEmpty() throws Exception {
    assertEquals("", LauncherUpdateCoordinator.offerText(new JSONObject("{\"apkUrl\":null}"), "apkUrl"));
    assertEquals("", LauncherUpdateCoordinator.offerText(new JSONObject("{\"sha256\":null}"), "sha256"));
    assertEquals("", LauncherUpdateCoordinator.offerText(new JSONObject("{}"), "apkUrl"));
    assertEquals("https://example.com/a.apk", LauncherUpdateCoordinator.offerText(
        new JSONObject("{\"apkUrl\":\"https://example.com/a.apk\"}"), "apkUrl"));
  }
}
