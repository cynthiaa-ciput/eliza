package ai.eliza.plugins.notifications;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;

public class NotificationHistoryPackageExplicitNullTest {
  @Test public void explicitNullHistoryTextIsEmpty() throws Exception {
    assertEquals("", NotificationMirror.historyText(new JSONObject("{\"packageName\":null}"), "packageName"));
    assertEquals("", NotificationMirror.historyText(new JSONObject("{\"signature\":null}"), "signature"));
    assertEquals("", NotificationMirror.historyText(new JSONObject("{}"), "packageName"));
    assertEquals("com.x", NotificationMirror.historyText(
        new JSONObject("{\"packageName\":\"com.x\"}"), "packageName"));
  }
}
