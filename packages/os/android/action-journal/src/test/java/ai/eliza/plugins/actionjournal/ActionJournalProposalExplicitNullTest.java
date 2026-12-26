package ai.eliza.plugins.actionjournal;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;

public class ActionJournalProposalExplicitNullTest {
  @Test
  public void explicitNullIsAbsentNotTheWordNull() throws Exception {
    assertNull(ActionJournalPlugin.nullableCallString(new JSONObject().put("proposalId", JSONObject.NULL), "proposalId"));
    assertNull(ActionJournalPlugin.nullableCallString(new JSONObject(), "proposalId"));
    assertEquals("null", ActionJournalPlugin.nullableCallString(new JSONObject().put("proposalId", "null"), "proposalId"));
    assertNull(ActionJournalPlugin.nullableCallString(new JSONObject().put("scope", JSONObject.NULL), "scope"));
    assertNull(ActionJournalPlugin.nullableCallString(new JSONObject(), "scope"));
    assertEquals("null", ActionJournalPlugin.nullableCallString(new JSONObject().put("scope", "null"), "scope"));
    assertNull(ActionJournalPlugin.nullableCallString(new JSONObject().put("kind", JSONObject.NULL), "kind"));
    assertNull(ActionJournalPlugin.nullableCallString(new JSONObject(), "kind"));
    assertEquals("null", ActionJournalPlugin.nullableCallString(new JSONObject().put("kind", "null"), "kind"));
  }
}
