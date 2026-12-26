package ai.eliza.os.agent;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;

public class AgentPluginExplicitNullTest {
  @Test
  public void explicitNullIsAbsentNotTheWordNull() throws Exception {
    assertNull(AgentPlugin.nullableCallString(new JSONObject().put("id", JSONObject.NULL), "id"));
    assertNull(AgentPlugin.nullableCallString(new JSONObject(), "id"));
    assertEquals("null", AgentPlugin.nullableCallString(new JSONObject().put("id", "null"), "id"));
    assertEquals("fallback", AgentPlugin.nullableCallString(new JSONObject().put("id", JSONObject.NULL), "id", "fallback"));
    assertNull(AgentPlugin.nullableCallString(new JSONObject().put("clientId", JSONObject.NULL), "clientId"));
    assertNull(AgentPlugin.nullableCallString(new JSONObject(), "clientId"));
    assertEquals("null", AgentPlugin.nullableCallString(new JSONObject().put("clientId", "null"), "clientId"));
    assertEquals("fallback", AgentPlugin.nullableCallString(new JSONObject().put("clientId", JSONObject.NULL), "clientId", "fallback"));
    assertNull(AgentPlugin.nullableCallString(new JSONObject().put("method", JSONObject.NULL), "method"));
    assertNull(AgentPlugin.nullableCallString(new JSONObject(), "method"));
    assertEquals("null", AgentPlugin.nullableCallString(new JSONObject().put("method", "null"), "method"));
    assertEquals("fallback", AgentPlugin.nullableCallString(new JSONObject().put("method", JSONObject.NULL), "method", "fallback"));
  }
}
