package ai.eliza.plugins.actionjournal;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.json.JSONObject;
import org.junit.Test;

public class ActionJournalStatusExplicitNullTest {
  @Test
  public void explicitNullStatusIsNotSettled() throws Exception {
    assertFalse(ActionJournal.settledStatus(new JSONObject("{\"status\":null}")));
  }

  @Test
  public void absentUnknownAndRealStatusesAreUnchanged() throws Exception {
    assertFalse(ActionJournal.settledStatus(new JSONObject("{}")));
    assertFalse(ActionJournal.settledStatus(new JSONObject("{\"status\":\"unknown\"}")));
    assertTrue(ActionJournal.settledStatus(new JSONObject("{\"status\":\"done\"}")));
  }
}
