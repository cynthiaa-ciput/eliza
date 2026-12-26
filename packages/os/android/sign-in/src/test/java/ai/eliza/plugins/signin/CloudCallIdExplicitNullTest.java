package ai.eliza.plugins.signin;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;

public class CloudCallIdExplicitNullTest {
  @Test
  public void explicitNullIsAbsentNotTheWordNull() throws Exception {
    assertNull(ElizaCloudPlugin.nullableCallString(new JSONObject().put("id", JSONObject.NULL), "id"));
    assertNull(ElizaCloudPlugin.nullableCallString(new JSONObject(), "id"));
    assertEquals("null", ElizaCloudPlugin.nullableCallString(new JSONObject().put("id", "null"), "id"));
    assertNull(ElizaCloudPlugin.nullableCallString(new JSONObject().put("method", JSONObject.NULL), "method"));
    assertNull(ElizaCloudPlugin.nullableCallString(new JSONObject(), "method"));
    assertEquals("null", ElizaCloudPlugin.nullableCallString(new JSONObject().put("method", "null"), "method"));
    assertNull(ElizaCloudPlugin.nullableCallString(new JSONObject().put("target", JSONObject.NULL), "target"));
    assertNull(ElizaCloudPlugin.nullableCallString(new JSONObject(), "target"));
    assertEquals("null", ElizaCloudPlugin.nullableCallString(new JSONObject().put("target", "null"), "target"));
    assertNull(ElizaCloudPlugin.nullableCallString(new JSONObject().put("grant", JSONObject.NULL), "grant"));
    assertNull(ElizaCloudPlugin.nullableCallString(new JSONObject(), "grant"));
    assertEquals("null", ElizaCloudPlugin.nullableCallString(new JSONObject().put("grant", "null"), "grant"));
  }
}
