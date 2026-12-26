package ai.eliza.plugins.signin;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;

public class ElizaSignInExplicitNullTest {
  @Test
  public void explicitNullIsAbsentNotTheWordNull() throws Exception {
    assertNull(ElizaSignInPlugin.nullableCallString(new JSONObject().put("environment", JSONObject.NULL), "environment"));
    assertNull(ElizaSignInPlugin.nullableCallString(new JSONObject(), "environment"));
    assertEquals("null", ElizaSignInPlugin.nullableCallString(new JSONObject().put("environment", "null"), "environment"));
    assertEquals("fallback", ElizaSignInPlugin.nullableCallString(new JSONObject().put("environment", JSONObject.NULL), "environment", "fallback"));
    assertNull(ElizaSignInPlugin.nullableCallString(new JSONObject().put("method", JSONObject.NULL), "method"));
    assertNull(ElizaSignInPlugin.nullableCallString(new JSONObject(), "method"));
    assertEquals("null", ElizaSignInPlugin.nullableCallString(new JSONObject().put("method", "null"), "method"));
    assertEquals("fallback", ElizaSignInPlugin.nullableCallString(new JSONObject().put("method", JSONObject.NULL), "method", "fallback"));
    assertNull(ElizaSignInPlugin.nullableCallString(new JSONObject().put("code", JSONObject.NULL), "code"));
    assertNull(ElizaSignInPlugin.nullableCallString(new JSONObject(), "code"));
    assertEquals("null", ElizaSignInPlugin.nullableCallString(new JSONObject().put("code", "null"), "code"));
    assertEquals("fallback", ElizaSignInPlugin.nullableCallString(new JSONObject().put("code", JSONObject.NULL), "code", "fallback"));
  }
}
