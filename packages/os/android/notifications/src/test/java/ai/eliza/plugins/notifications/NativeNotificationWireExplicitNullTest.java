package ai.eliza.plugins.notifications;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class NativeNotificationWireExplicitNullTest {
  @Test public void explicitNullEpochIsNoEpoch() throws Exception {
    org.junit.Assert.assertNull(NativeNotificationWire.epochOf(
        new JSONObject("{\"nativeEpoch\":null}")));
    org.junit.Assert.assertNull(NativeNotificationWire.epochOf(new JSONObject("{}")));
    assertEquals("123e4567-e89b-12d3-a456-426614174000", NativeNotificationWire.epochOf(
        new JSONObject("{\"nativeEpoch\":\"123e4567-e89b-12d3-a456-426614174000\"}")));
  }
}
