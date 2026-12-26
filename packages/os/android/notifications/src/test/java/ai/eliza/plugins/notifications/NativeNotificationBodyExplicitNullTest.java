package ai.eliza.plugins.notifications;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class NativeNotificationBodyExplicitNullTest {
  private static JSONObject notice(String bodyField) throws Exception {
    return new JSONObject("{\"id\":\"123e4567-e89b-12d3-a456-426614174000\","
        + "\"nativeEpoch\":\"123e4567-e89b-12d3-a456-426614174001\",\"nativeSequence\":1,"
        + "\"title\":\"Hi\",\"category\":\"general\",\"priority\":\"normal\",\"createdAt\":1"
        + bodyField + "}");
  }

  @Test
  public void explicitNullBodyIsEmptyNotTheWordNull() throws Exception {
    assertEquals("", NativeNotificationInbox.checked(notice(",\"body\":null")).getString("body"));
  }

  @Test
  public void absentAndRealBodiesAreUnchanged() throws Exception {
    assertEquals("", NativeNotificationInbox.checked(notice("")).getString("body"));
    assertEquals("hello", NativeNotificationInbox.checked(notice(",\"body\":\"hello\"")).getString("body"));
  }
}
