package ai.eliza.plugins.messages;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;

public class VoicemailDeletionIdExplicitNullTest {
  @Test public void explicitNullStagedIdIsNoId() throws Exception {
    assertNull(VoicemailStore.stagedId(new JSONObject("{\"id\":null}")));
    assertNull(VoicemailStore.stagedId(new JSONObject("{}")));
    assertEquals("42", VoicemailStore.stagedId(new JSONObject("{\"id\":\"42\"}")));
  }
}
