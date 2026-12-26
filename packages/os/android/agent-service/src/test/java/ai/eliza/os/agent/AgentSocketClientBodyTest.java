package ai.eliza.os.agent;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

import java.nio.charset.StandardCharsets;
import org.json.JSONObject;
import org.junit.Test;

public class AgentSocketClientBodyTest {
  @Test
  public void explicitNullBodyIsEmpty() throws Exception {
    assertEquals(0, AgentSocketClient.result(
        new JSONObject("{\"status\":200,\"body\":null}")).body().length);
  }

  @Test
  public void absentAndRealBodiesPassThrough() throws Exception {
    assertEquals(0, AgentSocketClient.result(
        new JSONObject("{\"status\":204}")).body().length);
    assertArrayEquals("hi".getBytes(StandardCharsets.UTF_8), AgentSocketClient.result(
        new JSONObject("{\"status\":200,\"body\":\"hi\"}")).body());
  }
}
