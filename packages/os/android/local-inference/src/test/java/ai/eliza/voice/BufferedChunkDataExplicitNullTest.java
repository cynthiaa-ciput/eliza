package ai.eliza.voice;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;

public class BufferedChunkDataExplicitNullTest {
  @Test public void explicitNullChunkDataIsMissing() throws Exception {
    try {
      BufferedStreamExchange.chunkData(new JSONObject("{\"dataBase64\":null}"));
      throw new AssertionError("explicit null chunk data was accepted");
    } catch (org.json.JSONException expected) {
    }
    try {
      BufferedStreamExchange.chunkData(new JSONObject("{}"));
      throw new AssertionError("absent chunk data was accepted");
    } catch (org.json.JSONException expected) {
    }
    assertEquals("aGVsbG8=", BufferedStreamExchange.chunkData(
        new JSONObject("{\"dataBase64\":\"aGVsbG8=\"}")));
  }
}
