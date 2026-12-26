package ai.eliza.os.agent.inference;

import static org.junit.Assert.assertEquals;

import java.util.List;
import org.json.JSONObject;
import org.junit.Test;

public class InferenceHostPathsExplicitNullTest {
  @Test
  public void explicitNullPathsAreNoPathNotTheWordNull() throws Exception {
    assertEquals(List.of(), InferenceHost.pathsOf(
        new JSONObject("{\"bundleDir\":null,\"routerFile\":null,\"files\":[null]}")));
  }

  @Test
  public void absentAndRealPathsAreUnchanged() throws Exception {
    assertEquals(List.of(), InferenceHost.pathsOf(new JSONObject("{}")));
    assertEquals(List.of("/models/r.gguf"), InferenceHost.pathsOf(
        new JSONObject("{\"routerFile\":\"/models/r.gguf\"}")));
  }
}
