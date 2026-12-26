package ai.eliza.plugins.calendar;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class CalendarEventGuardExplicitNullTest {
  @Test public void explicitNullExpectedTextIsEmpty() throws Exception {
    JSONObject expected = new JSONObject("{\"title\":null,\"body\":null,\"location\":null}");
    assertEquals("", CalendarEventGuard.expectedText(expected, "title"));
    assertEquals("", CalendarEventGuard.expectedText(expected, "body"));
    assertEquals("", CalendarEventGuard.expectedText(expected, "location"));
    assertEquals("", CalendarEventGuard.expectedText(new JSONObject("{}"), "title"));
    assertEquals("Dentist", CalendarEventGuard.expectedText(
        new JSONObject("{\"title\":\"Dentist\"}"), "title"));
  }
}
