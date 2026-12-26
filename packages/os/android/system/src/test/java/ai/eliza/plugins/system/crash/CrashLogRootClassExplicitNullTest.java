package ai.eliza.plugins.system.crash;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import org.json.JSONObject;
import org.junit.Test;

public class CrashLogRootClassExplicitNullTest {
  private static JSONObject entry(String rootClass) throws Exception {
    return new JSONObject(
        "{\"at\":1,\"source\":\"uncaught\",\"errorClass\":\"java.lang.Exception\""
            + rootClass
            + "}");
  }

  @Test
  public void explicitNullRootClassIsOmitted() throws Exception {
    assertFalse(CrashLog.redact(entry(",\"rootClass\":null")).has("rootClass"));
  }

  @Test
  public void absentAndRealRootClassesAreUnchanged() throws Exception {
    assertFalse(CrashLog.redact(entry("")).has("rootClass"));
    assertEquals(
        "java.lang.IllegalStateException",
        CrashLog.redact(entry(",\"rootClass\":\"java.lang.IllegalStateException\""))
            .getString("rootClass"));
  }
}
