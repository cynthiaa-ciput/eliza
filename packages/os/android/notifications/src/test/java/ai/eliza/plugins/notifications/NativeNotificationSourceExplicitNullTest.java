package ai.eliza.plugins.notifications;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;

public class NativeNotificationSourceExplicitNullTest {
  @Test
  public void explicitNullSourceIsNoSource() throws Exception {
    assertNull(NativeNotificationInbox.noticeSource(new JSONObject("{\"source\":null}")));
    assertNull(NativeNotificationInbox.noticeSource(new JSONObject("{}")));
    assertEquals("signal", NativeNotificationInbox.noticeSource(new JSONObject("{\"source\":\"signal\"}")));
  }
}
