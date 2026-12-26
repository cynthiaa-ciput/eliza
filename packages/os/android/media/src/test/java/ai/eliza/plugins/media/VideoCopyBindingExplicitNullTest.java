package ai.eliza.plugins.media;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class VideoCopyBindingExplicitNullTest {
  @Test public void explicitNullBindingIsNoBinding() throws Exception {
    assertEquals("", VideoCopyEdits.binding(new JSONObject("{\"binding\":null}")));
    assertEquals("", VideoCopyEdits.binding(new JSONObject("{}")));
    assertEquals("b1", VideoCopyEdits.binding(new JSONObject("{\"binding\":\"b1\"}")));
  }
}
