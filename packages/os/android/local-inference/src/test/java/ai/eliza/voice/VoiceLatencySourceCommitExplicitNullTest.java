package ai.eliza.voice;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.json.JSONObject;
import org.junit.Test;

public class VoiceLatencySourceCommitExplicitNullTest {
  private static String id(String identity) throws Exception {
    VoiceLatencyTrials.Trial trial = new VoiceLatencyTrials.Trial(7, "pipeline", "clock");
    return VoiceLatencyProbe.record(trial, new JSONObject(identity)).getString("id");
  }

  @Test
  public void explicitNullSourceCommitPrefixesNoCommit() throws Exception {
    assertTrue(id("{\"sourceCommit\":null}").startsWith("-"));
    assertFalse(id("{\"sourceCommit\":null}").startsWith("null-"));
  }

  @Test
  public void absentAndRealSourceCommitsAreUnchanged() throws Exception {
    assertTrue(id("{}").startsWith("-"));
    assertTrue(id("{\"sourceCommit\":\"abc123\"}").startsWith("abc123-"));
  }
}
