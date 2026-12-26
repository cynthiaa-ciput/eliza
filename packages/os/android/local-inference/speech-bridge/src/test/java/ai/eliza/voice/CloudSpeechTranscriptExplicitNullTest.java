package ai.eliza.voice;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class CloudSpeechTranscriptExplicitNullTest {
  private static String transcript(String event) {
    return CloudSpeechWire.control("{\"t\":\"stt\",\"event\":" + event + "}").transcript;
  }

  @Test
  public void explicitNullTranscriptIsEmpty() {
    assertEquals("", transcript("{\"type\":\"transcript-update\",\"transcript\":null}"));
  }

  @Test
  public void absentAndRealTranscriptsAreUnchanged() {
    assertEquals("", transcript("{\"type\":\"transcript-update\"}"));
    assertEquals("hello", transcript("{\"type\":\"transcript-update\",\"transcript\":\"hello\"}"));
  }
}
