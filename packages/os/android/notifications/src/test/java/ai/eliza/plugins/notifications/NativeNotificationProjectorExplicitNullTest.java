package ai.eliza.plugins.notifications;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class NativeNotificationProjectorExplicitNullTest {
  @Test
  public void explicitNullGroupKeyIsNoGroup() throws Exception {
    assertEquals("", NativeNotificationProjector.groupKey(new JSONObject("{\"groupKey\":null}")));
    assertEquals("", NativeNotificationProjector.groupKey(new JSONObject("{}")));
    assertEquals("mail", NativeNotificationProjector.groupKey(new JSONObject("{\"groupKey\":\"mail\"}")));
  }
}
