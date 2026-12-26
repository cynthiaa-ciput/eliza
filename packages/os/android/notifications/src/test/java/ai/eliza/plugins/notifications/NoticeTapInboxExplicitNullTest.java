package ai.eliza.plugins.notifications;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class NoticeTapInboxExplicitNullTest {
  @Test public void explicitNullTapFieldsAreMissing() throws Exception {
    try {
      NoticeTapInbox.text(new JSONObject("{\"operationId\":null}"), "operationId");
      throw new AssertionError("explicit null was accepted");
    } catch (IllegalStateException expected) {
    }
    try {
      NoticeTapInbox.text(new JSONObject("{}"), "operationId");
      throw new AssertionError("explicit null was accepted");
    } catch (IllegalStateException expected) {
    }
    assertEquals("op1", NoticeTapInbox.text(
        new JSONObject("{\"operationId\":\"op1\"}"), "operationId"));
    org.junit.Assert.assertFalse(NoticeTapInbox.tokenMatches("null",
        new JSONObject("{\"token\":null}")));
    org.junit.Assert.assertFalse(NoticeTapInbox.tokenMatches("null", new JSONObject("{}")));
    org.junit.Assert.assertTrue(NoticeTapInbox.tokenMatches("t1",
        new JSONObject("{\"token\":\"t1\"}")));
  }
}
