package ai.eliza.plugins.securestore.nativeonly;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class PaymentCardRecordsPreviousExplicitNullTest {
  @Test public void explicitNullPreviousFieldsAreEmpty() throws Exception {
    JSONObject previous = new JSONObject(
        "{\"cvv\":null,\"pin\":null,\"billingAddress\":null,\"notes\":null}");
    for (String field : new String[] {"cvv", "pin", "billingAddress", "notes"})
      assertEquals("", PaymentCardRecords.previousText(previous, field));
    assertEquals("", PaymentCardRecords.previousText(new JSONObject("{}"), "cvv"));
    assertEquals("", PaymentCardRecords.previousText(null, "cvv"));
    assertEquals("123", PaymentCardRecords.previousText(
        new JSONObject("{\"cvv\":\"123\"}"), "cvv"));
  }
}
