package ai.eliza.plugins.clock;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class ClockRemoteIdExplicitNullTest {
  @Test public void explicitNullRemoteIdUsesLocalIdentity() throws Exception {
    assertEquals("alarm-7", ClockAlerts.remoteId(new JSONObject("{\"remoteId\":null}"), "alarm", 7));
    assertEquals("alarm-7", ClockAlerts.remoteId(new JSONObject("{}"), "alarm", 7));
    assertEquals("timer-3", ClockAlerts.remoteId(new JSONObject("{\"remoteId\":null}"), "timer", 3));
  }

  @Test public void realRemoteIdIsKept() throws Exception {
    assertEquals("remote-1", ClockAlerts.remoteId(new JSONObject("{\"remoteId\":\"remote-1\"}"), "alarm", 7));
    assertEquals("", ClockAlerts.remoteId(new JSONObject("{\"remoteId\":\"\"}"), "alarm", 7));
  }
}
