package ai.eliza.plugins.securestore.nativeonly;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class PaymentCardVaultStoreExplicitNullTest {
  @Test public void explicitNullCardIdIsCorrupt() throws Exception {
    try {
      PaymentCardVaultStore.recordId(new JSONObject("{\"id\":null}"));
      throw new AssertionError("explicit null was accepted");
    } catch (org.json.JSONException expected) {
    }
    try {
      PaymentCardVaultStore.recordId(new JSONObject("{}"));
      throw new AssertionError("absent id was accepted");
    } catch (org.json.JSONException expected) {
    }
    assertEquals("card1", PaymentCardVaultStore.recordId(new JSONObject("{\"id\":\"card1\"}")));
  }
}
