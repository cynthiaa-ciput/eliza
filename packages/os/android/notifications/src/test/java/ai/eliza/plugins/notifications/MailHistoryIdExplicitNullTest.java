package ai.eliza.plugins.notifications;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class MailHistoryIdExplicitNullTest {
  @Test
  public void explicitNullHistoryIdOrdersAsAbsent() throws Exception {
    assertEquals("0", MailHistoryReconciliation.historyId(new JSONObject("{\"historyId\":null}")));
    assertEquals("0", MailHistoryReconciliation.historyId(new JSONObject("{}")));
    assertEquals("42", MailHistoryReconciliation.historyId(new JSONObject("{\"historyId\":\"42\"}")));
  }
}
