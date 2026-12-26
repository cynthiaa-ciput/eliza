package ai.eliza.plugins.notifications;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;

public class NoticeApprovalDigestExplicitNullTest {
  @Test public void explicitNullApprovalDigestIsEmpty() throws Exception {
    assertEquals("", NoticeDelivery.approvalDigest(new JSONObject("{\"digest\":null}")));
    assertEquals("", NoticeDelivery.approvalDigest(new JSONObject("{}")));
    assertEquals("abc123", NoticeDelivery.approvalDigest(new JSONObject("{\"digest\":\"abc123\"}")));
  }
}
