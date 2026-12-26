package ai.eliza.plugins.reminders;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;

public class ReminderOccurrenceExplicitNullTest {
  @Test public void explicitNullOccurrenceIsNoOccurrence() throws Exception {
    assertNull(ReminderStore.occurrenceId(new JSONObject("{\"occurrenceId\":null}")));
    assertNull(ReminderStore.occurrenceId(new JSONObject("{}")));
    assertEquals("occ-1", ReminderStore.occurrenceId(
        new JSONObject("{\"occurrenceId\":\"occ-1\"}")));
  }
}
