package ai.eliza.plugins.notifications;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;

public class NativeNotificationProjectionExplicitNullTest {
  @Test
  public void explicitNullEpochIsNoEpochNotTheWordNull() throws Exception {
    assertNull(NativeNotificationProjection.epochOf(new JSONObject("{\"nativeEpoch\":null}")));
  }

  @Test
  public void absentAndRealEpochsAreUnchanged() throws Exception {
    assertNull(NativeNotificationProjection.epochOf(new JSONObject("{}")));
    assertEquals("epoch-1", NativeNotificationProjection.epochOf(new JSONObject("{\"nativeEpoch\":\"epoch-1\"}")));
  }
}
