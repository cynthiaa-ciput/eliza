package ai.eliza.plugins.agent.embedded;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;

public class EmbeddedAgentPluginExplicitNullTest {
  @Test
  public void explicitNullIsAbsentNotTheWordNull() throws Exception {
    assertNull(EmbeddedAgentPlugin.nullableCallString(new JSONObject().put("method", JSONObject.NULL), "method"));
    assertNull(EmbeddedAgentPlugin.nullableCallString(new JSONObject(), "method"));
    assertEquals("null", EmbeddedAgentPlugin.nullableCallString(new JSONObject().put("method", "null"), "method"));
    assertNull(EmbeddedAgentPlugin.nullableCallString(new JSONObject().put("path", JSONObject.NULL), "path"));
    assertNull(EmbeddedAgentPlugin.nullableCallString(new JSONObject(), "path"));
    assertEquals("null", EmbeddedAgentPlugin.nullableCallString(new JSONObject().put("path", "null"), "path"));
    assertNull(EmbeddedAgentPlugin.nullableCallString(new JSONObject().put("id", JSONObject.NULL), "id"));
    assertNull(EmbeddedAgentPlugin.nullableCallString(new JSONObject(), "id"));
    assertEquals("null", EmbeddedAgentPlugin.nullableCallString(new JSONObject().put("id", "null"), "id"));
  }
}
