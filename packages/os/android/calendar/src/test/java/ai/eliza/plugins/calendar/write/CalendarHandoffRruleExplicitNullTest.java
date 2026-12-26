package ai.eliza.plugins.calendar.write;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class CalendarHandoffRruleExplicitNullTest {
  @Test public void explicitNullRruleIsNoRule() throws Exception {
    assertEquals("", CalendarInsertHandoff.rule(new JSONObject("{\"rrule\":null}")));
    assertEquals("", CalendarInsertHandoff.rule(new JSONObject("{}")));
    assertEquals("FREQ=DAILY", CalendarInsertHandoff.rule(
        new JSONObject("{\"rrule\":\"FREQ=DAILY\"}")));
  }
}
