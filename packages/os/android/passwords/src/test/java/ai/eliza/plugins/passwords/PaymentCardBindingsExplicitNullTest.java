package ai.eliza.plugins.passwords;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import ai.eliza.plugins.securestore.nativeonly.PaymentCardRecords;
import java.util.List;
import org.json.JSONObject;
import org.junit.Test;

public class PaymentCardBindingsExplicitNullTest {
  @Test
  public void explicitNullBindingIsNoBinding() throws Exception {
    assertTrue(PaymentCardRecords.bindings(new JSONObject("{\"bindings\":[null]}")).isEmpty());
  }

  @Test
  public void absentAndRealBindingsAreUnchanged() throws Exception {
    assertTrue(PaymentCardRecords.bindings(new JSONObject("{}")).isEmpty());
    assertEquals(
        List.of("web"), PaymentCardRecords.bindings(new JSONObject("{\"bindings\":[\"web\"]}")));
  }
}
