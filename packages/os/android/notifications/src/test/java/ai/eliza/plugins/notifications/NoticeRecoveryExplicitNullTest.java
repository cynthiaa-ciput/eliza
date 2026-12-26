package ai.eliza.plugins.notifications;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class NoticeRecoveryExplicitNullTest {
  private static JSONObject entry(String status) throws Exception {
    return new JSONObject(
        "{\"scope\":\"s\",\"proposalId\":\"p\",\"operationId\":\"op\","
            + "\"phase\":\"terminal\",\"status\":" + status + ",\"attemptId\":\"a1\","
            + "\"record\":{\"ownerId\":\"o\",\"agentId\":\"ag\",\"sessionId\":\"se\","
            + "\"origin\":\"or\",\"installationId\":\"in\",\"enrollmentId\":\"en\","
            + "\"digest\":\"d\",\"workflow\":{},"
            + "\"operation\":{\"type\":\"post_notification\",\"title\":\"T\",\"body\":\"B\"}}}");
  }

  @Test
  public void explicitNullStatusRecoversFromReceiptLikeUnknown() throws Exception {
    JSONObject entry = entry("null");
    String binding = NoticeRecovery.binding(entry, "s", "p");
    JSONObject out = NoticeRecovery.recover(entry, "s", "p", binding,
        (id, bound, title, body) -> "succeeded");
    assertEquals("succeeded", out.getString("status"));
  }

  @Test
  public void realTerminalStatusIsLeftAlone() throws Exception {
    JSONObject entry = entry("\"failed\"");
    String binding = NoticeRecovery.binding(entry, "s", "p");
    JSONObject out = NoticeRecovery.recover(entry, "s", "p", binding,
        (id, bound, title, body) -> "succeeded");
    assertEquals("failed", out.getString("status"));
  }
}
