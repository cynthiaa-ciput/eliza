package ai.eliza.plugins.calendar;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class CalendarEventGuardExplicitNullTest {
  @Test public void explicitNullExpectedTextIsEmpty() throws Exception {
    JSONObject expected = new JSONObject("{\"title\":null,\"body\":null,\"location\":null}");
    for (String field : new String[] {"title", "body", "location"})
      assertEquals("", CalendarEventGuard.expectedText(expected, field));
    assertEquals("", CalendarEventGuard.expectedText(new JSONObject("{}"), "title"));
    assertEquals("null", CalendarEventGuard.expectedText(
        new JSONObject("{\"title\":\"null\"}"), "title"));
  }
}
