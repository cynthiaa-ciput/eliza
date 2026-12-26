package ai.eliza.os.agent.inference;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;

public class InferenceTranscriptExplicitNullTest {
  @Test public void explicitNullTranscriptIsEmpty() throws Exception {
    assertEquals("", InferenceHost.transcriptText(new JSONObject("{\"transcript\":null}")));
    assertEquals("", InferenceHost.transcriptText(new JSONObject("{}")));
    assertEquals("hello", InferenceHost.transcriptText(new JSONObject("{\"transcript\":\"hello\"}")));
  }
}
