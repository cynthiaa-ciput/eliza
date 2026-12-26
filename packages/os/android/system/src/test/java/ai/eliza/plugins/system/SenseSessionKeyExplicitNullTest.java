package ai.eliza.plugins.system;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;

public class SenseSessionKeyExplicitNullTest {
  @Test
  public void explicitNullIsAbsentNotTheWordNull() throws Exception {
    assertNull(SensePlugin.nullableCallString(new JSONObject().put("bindingId", JSONObject.NULL), "bindingId"));
    assertNull(SensePlugin.nullableCallString(new JSONObject(), "bindingId"));
    assertEquals("null", SensePlugin.nullableCallString(new JSONObject().put("bindingId", "null"), "bindingId"));
    assertNull(SensePlugin.nullableCallString(new JSONObject().put("sessionKey", JSONObject.NULL), "sessionKey"));
    assertNull(SensePlugin.nullableCallString(new JSONObject(), "sessionKey"));
    assertEquals("null", SensePlugin.nullableCallString(new JSONObject().put("sessionKey", "null"), "sessionKey"));
    assertNull(SensePlugin.nullableCallString(new JSONObject().put("accountRef", JSONObject.NULL), "accountRef"));
    assertNull(SensePlugin.nullableCallString(new JSONObject(), "accountRef"));
    assertEquals("null", SensePlugin.nullableCallString(new JSONObject().put("accountRef", "null"), "accountRef"));
  }
}
