package ai.eliza.systemupdater;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class UpdateChannelFingerprintExplicitNullTest {
  @Test public void explicitNullFingerprintIsMissing() throws Exception {
    try {
      UpdateChannel.buildFingerprint(new JSONObject("{\"buildFingerprint\":null}"));
      throw new AssertionError("explicit null was accepted");
    } catch (org.json.JSONException expected) {
    }
    try {
      UpdateChannel.buildFingerprint(new JSONObject("{}"));
      throw new AssertionError("explicit null was accepted");
    } catch (org.json.JSONException expected) {
    }
    assertEquals("other/build", UpdateChannel.buildFingerprint(
        new JSONObject("{\"buildFingerprint\":\"other/build\"}")));
  }
}
