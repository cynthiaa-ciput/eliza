package ai.eliza.plugins.calendar;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class CalendarCreationStatusExplicitNullTest {
  @Test public void explicitNullStatusIsUnknown() throws Exception {
    assertEquals("unknown", CalendarCreationStore.status(new JSONObject("{\"status\":null}")));
    assertEquals("unknown", CalendarCreationStore.status(new JSONObject("{}")));
    assertEquals("saved", CalendarCreationStore.status(new JSONObject("{\"status\":\"saved\"}")));
  }

  @Test public void explicitNullStatusRowsAreNeverRetiredAsSettled() throws Exception {
    JSONObject all = new JSONObject();
    for (int i = 0; i < CalendarCreationStore.RETAINED_SETTLED + 1; i++)
      all.put("row" + i, new JSONObject("{\"status\":null,\"acknowledged\":true,\"seq\":" + i + "}"));
    CalendarCreationStore.retire(all);
    assertEquals(CalendarCreationStore.RETAINED_SETTLED + 1, all.length());
  }
}
