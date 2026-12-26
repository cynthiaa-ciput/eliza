package ai.eliza.plugins.messages;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class ReviewedSmsSendExplicitNullTest {
  @Test public void explicitNullJournalIsUnavailable() throws Exception {
    try {
      ReviewedSmsSend.journalText("{\"journal\":null}");
      throw new AssertionError("explicit null was accepted");
    } catch (org.json.JSONException expected) {
    }
    try {
      ReviewedSmsSend.journalText("{}");
      throw new AssertionError("absent journal was accepted");
    } catch (org.json.JSONException expected) {
    }
    assertEquals("{}", ReviewedSmsSend.journalText("{\"journal\":\"{}\"}"));
  }
}
