package ai.eliza.os.agent;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;

public class AgentHealthExplicitNullTest {
  @Test public void explicitNullHealthTextIsNoValue() throws Exception {
    assertNull(AgentService.healthText(new JSONObject("{\"runtime\":null}"), "runtime"));
    assertNull(AgentService.healthText(new JSONObject("{\"agentState\":null}"), "agentState"));
    assertNull(AgentService.healthText(new JSONObject("{}"), "runtime"));
    assertEquals("ok", AgentService.healthText(new JSONObject("{\"runtime\":\"ok\"}"), "runtime"));
  }
}
