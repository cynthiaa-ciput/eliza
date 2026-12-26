package ai.eliza.plugins.contacts;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class ContactsRemovalStatusExplicitNullTest {
  @Test
  public void explicitNullStatusIsUnknown() throws Exception {
    assertEquals("unknown", ContactsEditor.removalStatus(new JSONObject("{\"status\":null}")));
    assertEquals("unknown", ContactsEditor.removalStatus(new JSONObject("{}")));
    assertEquals("deleted", ContactsEditor.removalStatus(new JSONObject("{\"status\":\"deleted\"}")));
  }
}
