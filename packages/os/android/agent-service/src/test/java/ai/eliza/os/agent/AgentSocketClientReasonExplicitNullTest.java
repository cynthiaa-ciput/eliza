package ai.eliza.os.agent;

import static org.junit.Assert.assertEquals;

import java.nio.charset.StandardCharsets;
import org.junit.Test;

public class AgentSocketClientReasonExplicitNullTest {
  @Test
  public void explicitNullReasonFallsBackToError() {
    assertEquals("stale", AgentSocketClient.reasonOf(
        "{\"reason\":null,\"error\":\"stale\"}".getBytes(StandardCharsets.UTF_8)));
    String raw = "{\"reason\":null,\"error\":null}";
    assertEquals(raw, AgentSocketClient.reasonOf(raw.getBytes(StandardCharsets.UTF_8)));
    assertEquals("denied", AgentSocketClient.reasonOf(
        "{\"reason\":\"denied\"}".getBytes(StandardCharsets.UTF_8)));
  }
}
