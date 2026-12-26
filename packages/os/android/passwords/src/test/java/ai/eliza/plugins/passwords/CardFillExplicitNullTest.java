package ai.eliza.plugins.passwords;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.util.Map;
import org.json.JSONObject;
import org.junit.Test;

public class CardFillExplicitNullTest {
  private static PasswordFormPolicy.Target target() {
    return new PasswordFormPolicy.Target(PasswordFormPolicy.TargetKind.CARD, "https://example.com", null,
        null, null, null, null, "number", "name", "expiry", "month", "year", "cvv",
        "zip", "street", "city", "region", "country");
  }

  @Test public void explicitNullOptionalFieldsFillNothing() throws Exception {
    JSONObject record = new JSONObject("{\"cardNumber\":\"4111\",\"expiryMonth\":1,\"expiryYear\":2030,"
        + "\"cardholderName\":null,\"cvv\":null,\"billingZip\":null,\"billingAddress\":null,"
        + "\"billingCity\":null,\"billingRegion\":null,\"billingCountry\":null}");
    Map<Object, String> values = CardFill.values(record, target(), true);
    assertEquals("4111", values.get("number"));
    assertFalse(values.containsValue("null"));
    assertFalse(values.containsKey("name"));
    assertFalse(values.containsKey("cvv"));
    assertFalse(values.containsKey("zip"));
  }

  @Test public void realOptionalFieldsStillFill() throws Exception {
    JSONObject record = new JSONObject("{\"cardNumber\":\"4111\",\"expiryMonth\":1,\"expiryYear\":2030,"
        + "\"cardholderName\":\"Ada\",\"billingZip\":\"12345\"}");
    Map<Object, String> values = CardFill.values(record, target(), true);
    assertEquals("Ada", values.get("name"));
    assertEquals("12345", values.get("zip"));
  }
}
