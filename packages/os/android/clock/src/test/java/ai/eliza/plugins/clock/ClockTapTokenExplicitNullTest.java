package ai.eliza.plugins.clock;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;

public class ClockTapTokenExplicitNullTest {
  @Test
  public void explicitNullIsAbsentNotTheWordNull() throws Exception {
    assertNull(ClockAlertsPlugin.nullableCallString(new JSONObject().put("token", JSONObject.NULL), "token"));
    assertNull(ClockAlertsPlugin.nullableCallString(new JSONObject(), "token"));
    assertEquals("null", ClockAlertsPlugin.nullableCallString(new JSONObject().put("token", "null"), "token"));
  }
}
