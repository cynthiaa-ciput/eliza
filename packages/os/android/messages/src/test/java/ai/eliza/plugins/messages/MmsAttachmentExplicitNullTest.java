package ai.eliza.plugins.messages;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;

public class MmsAttachmentExplicitNullTest {
  @Test public void explicitNullAttachmentFieldIsMissing() throws Exception {
    JSONObject a = new JSONObject("{\"contentType\":\"image/png\",\"name\":null}");
    assertNull(TelephonyPlugin.attachmentField(a, "name"));
    assertEquals("image/png", TelephonyPlugin.attachmentField(a, "contentType"));
    assertNull(TelephonyPlugin.attachmentField(new JSONObject("{}"), "name"));
    assertEquals("a.png", TelephonyPlugin.attachmentField(
        new JSONObject("{\"name\":\"a.png\"}"), "name"));
  }
}
