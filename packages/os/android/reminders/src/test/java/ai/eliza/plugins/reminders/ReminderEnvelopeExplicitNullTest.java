package ai.eliza.plugins.reminders;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class ReminderEnvelopeExplicitNullTest {
  @Test
  public void explicitNullValueIsTheFallback() throws Exception {
    JSONObject data = new JSONObject("{\"name\":null,\"count\":null}");
    assertEquals("fallback", ReminderEnvelope.stringValue(data, "name", "fallback"));
    assertEquals(7, ReminderEnvelope.intValue(data, "count", 7));
  }

  @Test
  public void absentAndRealValuesAreUnchanged() throws Exception {
    JSONObject data = new JSONObject("{\"name\":\"real\",\"count\":3}");
    assertEquals("fallback", ReminderEnvelope.stringValue(data, "missing", "fallback"));
    assertEquals("real", ReminderEnvelope.stringValue(data, "name", "fallback"));
    assertEquals(7, ReminderEnvelope.intValue(data, "missing", 7));
    assertEquals(3, ReminderEnvelope.intValue(data, "count", 7));
  }
}
