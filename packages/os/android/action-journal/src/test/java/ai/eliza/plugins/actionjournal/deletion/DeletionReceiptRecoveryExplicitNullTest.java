package ai.eliza.plugins.actionjournal.deletion;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class DeletionReceiptRecoveryExplicitNullTest {
  @Test public void explicitNullBindingBindsNothing() throws Exception {
    org.junit.Assert.assertFalse(DeletionReceiptRecovery.bound(
        new JSONObject("{\"operationHash\":null}"),
        new JSONObject("{\"operationHash\":null}"), "operationHash"));
    org.junit.Assert.assertFalse(DeletionReceiptRecovery.bound(
        new JSONObject("{}"), new JSONObject("{}"), "operationHash"));
    org.junit.Assert.assertTrue(DeletionReceiptRecovery.bound(
        new JSONObject("{\"operationHash\":\"abc\"}"),
        new JSONObject("{\"operationHash\":\"abc\"}"), "operationHash"));
    try {
      DeletionReceiptRecovery.text(new JSONObject("{\"phase\":null}"), "phase");
      throw new AssertionError("explicit null was accepted");
    } catch (org.json.JSONException expected) {
    }
    assertEquals("deleted", DeletionReceiptRecovery.text(
        new JSONObject("{\"phase\":\"deleted\"}"), "phase"));
  }
}
