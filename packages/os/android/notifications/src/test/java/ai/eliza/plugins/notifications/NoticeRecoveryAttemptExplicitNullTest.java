package ai.eliza.plugins.notifications;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class NoticeRecoveryAttemptExplicitNullTest {
  @Test public void explicitNullAttemptIdIsNoAttempt() throws Exception {
    assertEquals("", NoticeRecovery.attemptId(new JSONObject("{\"attemptId\":null}")));
    assertEquals("", NoticeRecovery.attemptId(new JSONObject("{}")));
    assertEquals("a1", NoticeRecovery.attemptId(new JSONObject("{\"attemptId\":\"a1\"}")));
  }
}
