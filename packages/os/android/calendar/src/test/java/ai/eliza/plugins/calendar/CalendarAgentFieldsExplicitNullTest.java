package ai.eliza.plugins.calendar;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.json.JSONObject;
import org.junit.Test;

public class CalendarAgentFieldsExplicitNullTest {
  @Test
  public void explicitNullFieldIsEmpty() throws Exception {
    assertTrue(
        CalendarPlugin.sameAgentFields(new JSONObject("{\"title\":null}"), new JSONObject("{}")));
    assertFalse(
        CalendarPlugin.sameAgentFields(
            new JSONObject("{\"title\":null}"), new JSONObject("{\"title\":\"null\"}")));
  }

  @Test
  public void absentAndRealFieldsAreUnchanged() throws Exception {
    assertTrue(CalendarPlugin.sameAgentFields(new JSONObject("{}"), new JSONObject("{}")));
    assertTrue(
        CalendarPlugin.sameAgentFields(
            new JSONObject("{\"title\":\"real\"}"), new JSONObject("{\"title\":\"real\"}")));
    assertFalse(
        CalendarPlugin.sameAgentFields(
            new JSONObject("{\"title\":\"real\"}"), new JSONObject("{}")));
  }
}
