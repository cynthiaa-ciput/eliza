package ai.eliza.voice;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class LiveSegmentModeExplicitNullTest {
  @Test public void explicitNullModeIsUnknown() throws Exception {
    assertEquals("unknown", LiveSegmentPipe.mode(new JSONObject("{\"mode\":null}")));
    assertEquals("unknown", LiveSegmentPipe.mode(new JSONObject("{}")));
    assertEquals("final", LiveSegmentPipe.mode(new JSONObject("{\"mode\":\"final\"}")));
  }
}
