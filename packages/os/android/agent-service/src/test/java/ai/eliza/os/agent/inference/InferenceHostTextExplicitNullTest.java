package ai.eliza.os.agent.inference;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class InferenceHostTextExplicitNullTest {
  @Test
  public void explicitNullTextIsNoTextNotTheWordNull() throws Exception {
    assertEquals("", InferenceHost.textOf(new JSONObject("{\"text\":null}")));
  }

  @Test
  public void absentAndRealTextAreUnchanged() throws Exception {
    assertEquals("", InferenceHost.textOf(new JSONObject("{}")));
    assertEquals("hello", InferenceHost.textOf(new JSONObject("{\"text\":\"hello\"}")));
  }
}
