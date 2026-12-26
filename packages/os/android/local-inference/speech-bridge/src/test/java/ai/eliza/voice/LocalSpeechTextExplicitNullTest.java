package ai.eliza.voice;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;

public class LocalSpeechTextExplicitNullTest {
  @Test
  public void explicitNullIsAbsentNotTheWordNull() throws Exception {
    assertNull(LocalSpeechBridgePlugin.nullableCallString(new JSONObject().put("text", JSONObject.NULL), "text"));
    assertNull(LocalSpeechBridgePlugin.nullableCallString(new JSONObject(), "text"));
    assertEquals("null", LocalSpeechBridgePlugin.nullableCallString(new JSONObject().put("text", "null"), "text"));
    assertNull(LocalSpeechBridgePlugin.nullableCallString(new JSONObject().put("requestId", JSONObject.NULL), "requestId"));
    assertNull(LocalSpeechBridgePlugin.nullableCallString(new JSONObject(), "requestId"));
    assertEquals("null", LocalSpeechBridgePlugin.nullableCallString(new JSONObject().put("requestId", "null"), "requestId"));
    assertNull(LocalSpeechBridgePlugin.nullableCallString(new JSONObject().put("recordingId", JSONObject.NULL), "recordingId"));
    assertNull(LocalSpeechBridgePlugin.nullableCallString(new JSONObject(), "recordingId"));
    assertEquals("null", LocalSpeechBridgePlugin.nullableCallString(new JSONObject().put("recordingId", "null"), "recordingId"));
  }
}
