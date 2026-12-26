package ai.eliza.plugins.agent.runtime;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class LocalRuntimeChunkDataExplicitNullTest {
  @Test public void explicitNullChunkDataIsMissing() throws Exception {
    try {
      LocalRuntimeSocket.chunkData(new JSONObject("{\"dataBase64\":null}"));
      throw new AssertionError("explicit null was accepted");
    } catch (java.io.IOException expected) {
    }
    try {
      LocalRuntimeSocket.chunkData(new JSONObject("{}"));
      throw new AssertionError("explicit null was accepted");
    } catch (java.io.IOException expected) {
    }
    assertEquals("aGVsbG8=", LocalRuntimeSocket.chunkData(
        new JSONObject("{\"dataBase64\":\"aGVsbG8=\"}")));
  }
}
