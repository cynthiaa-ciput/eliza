package ai.eliza.voice;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class VoiceBundleEspeakExplicitNullTest {
  @Test public void explicitNullEspeakDirIsAbsent() throws Exception {
    assertEquals("", VoiceBundleAssets.espeakDir(new JSONObject("{\"espeakDir\":null}")));
    assertEquals("", VoiceBundleAssets.espeakDir(new JSONObject("{}")));
    assertEquals("tts/espeak", VoiceBundleAssets.espeakDir(
        new JSONObject("{\"espeakDir\":\"tts/espeak\"}")));
  }
}
