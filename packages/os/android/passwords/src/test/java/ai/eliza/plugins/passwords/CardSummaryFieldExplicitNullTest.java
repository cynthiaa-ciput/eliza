package ai.eliza.plugins.passwords;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class CardSummaryFieldExplicitNullTest {
  @Test
  public void explicitNullCardSummaryFieldIsEmpty() throws Exception {
    JSONObject card = new JSONObject("{\"cardholderName\":null,\"billingZip\":null}");
    assertEquals("", PasswordsPlugin.cardSummaryField(card, "cardholderName"));
    assertEquals("", PasswordsPlugin.cardSummaryField(card, "billingZip"));
    assertEquals("94110", PasswordsPlugin.cardSummaryField(new JSONObject("{\"billingZip\":\"94110\"}"), "billingZip"));
  }
}
