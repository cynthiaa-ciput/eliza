package ai.eliza.plugins.passwords;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class CardEditorExplicitNullTest {
  @Test
  public void explicitNullAddressFieldsAreEmptyNotTheWordNull() throws Exception {
    JSONObject entry = new JSONObject("{\"last4\":null,\"billingAddress\":null,\"billingCity\":null,"
        + "\"billingRegion\":null,\"billingCountry\":null}");
    for (String field : new String[] {"last4", "billingAddress", "billingCity", "billingRegion", "billingCountry"}) {
      assertEquals("", CardEditor.text(entry, field));
    }
  }

  @Test
  public void absentAndRealFieldsAreUnchanged() throws Exception {
    assertEquals("", CardEditor.text(new JSONObject("{}"), "billingAddress"));
    assertEquals("1 Main St", CardEditor.text(new JSONObject("{\"billingAddress\":\"1 Main St\"}"), "billingAddress"));
  }
}
