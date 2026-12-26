package ai.eliza.plugins.actionjournal.deletion;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class DeletionReceiptRecoveryExplicitNullTest {
  private static JSONObject entry(String status) throws Exception {
    return new JSONObject(
        "{\"scope\":\"s\",\"proposalId\":\"p\",\"operationHash\":\"h\","
            + "\"operationId\":\"op\",\"phase\":\"terminal\",\"status\":" + status + ","
            + "\"nativeDispatchClaim\":{\"kind\":\"deletion\",\"operationId\":\"op\","
            + "\"owner\":{\"id\":\"o\"}},"
            + "\"record\":{\"operation\":{\"type\":\"calendar_delete\","
            + "\"target\":{\"eventId\":\"e\"}}}}");
  }

  private static JSONObject receipt() throws Exception {
    return new JSONObject(
        "{\"id\":\"op\",\"owner\":{\"id\":\"o\"},\"phase\":\"deleted\","
            + "\"outcome\":{\"status\":\"deleted\"},"
            + "\"target\":{\"eventId\":\"e\",\"sourceId\":\"src\",\"revision\":\"r\","
            + "\"journalBinding\":{\"scope\":\"s\",\"proposalId\":\"p\","
            + "\"operationHash\":\"h\"}}}");
  }

  @Test
  public void explicitNullStatusRecoversFromReceiptLikeUnknown() throws Exception {
    JSONObject out = DeletionReceiptRecovery.recover(entry("null"), receipt(), null);
    assertEquals("succeeded", out.getString("status"));
  }

  @Test
  public void realTerminalStatusIsLeftAlone() throws Exception {
    JSONObject out = DeletionReceiptRecovery.recover(entry("\"failed\""), receipt(), null);
    assertEquals("failed", out.getString("status"));
  }
}
