package ai.eliza.plugins.actionjournal.deletion;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class DeferredDeletionKindExplicitNullTest {
  @Test
  public void explicitNullKindIsTheCalendarDefaultNotTheWordNull() throws Exception {
    assertEquals("calendar", DeferredDeletionJournal.kindOf(new JSONObject("{\"kind\":null}")));
  }

  @Test
  public void absentAndRealKindsAreUnchanged() throws Exception {
    assertEquals("calendar", DeferredDeletionJournal.kindOf(new JSONObject("{}")));
    assertEquals("message", DeferredDeletionJournal.kindOf(new JSONObject("{\"kind\":\"message\"}")));
  }
}
