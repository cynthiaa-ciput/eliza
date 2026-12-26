package ai.eliza.plugins.notifications;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;

public class NativeNotificationWithdrawalEpochExplicitNullTest {
  @Test public void explicitNullEpochIsNoEpoch() throws Exception {
    assertNull(NativeNotificationWire.epoch(new JSONObject("{\"nativeEpoch\":null}")));
    assertNull(NativeNotificationWire.epoch(new JSONObject("{}")));
    assertEquals("123e4567-e89b-12d3-a456-426614174000", NativeNotificationWire.epoch(
        new JSONObject("{\"nativeEpoch\":\"123e4567-e89b-12d3-a456-426614174000\"}")));
  }
}
