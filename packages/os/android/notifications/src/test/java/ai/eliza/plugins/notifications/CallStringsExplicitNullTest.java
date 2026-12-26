package ai.eliza.plugins.notifications;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 35, manifest = Config.NONE)
public class CallStringsExplicitNullTest {
  @Test
  public void explicitNullIsAbsentNotTheWordNull() throws Exception {
    assertNull(CallStrings.nullableCallString(new JSONObject().put("operationId", JSONObject.NULL), "operationId"));
    assertNull(CallStrings.nullableCallString(new JSONObject(), "operationId"));
    assertEquals("null", CallStrings.nullableCallString(new JSONObject().put("operationId", "null"), "operationId"));
    assertEquals("fallback", CallStrings.nullableCallString(new JSONObject().put("operationId", JSONObject.NULL), "operationId", "fallback"));
    assertNull(CallStrings.nullableCallString(new JSONObject().put("title", JSONObject.NULL), "title"));
    assertNull(CallStrings.nullableCallString(new JSONObject(), "title"));
    assertEquals("null", CallStrings.nullableCallString(new JSONObject().put("title", "null"), "title"));
    assertEquals("fallback", CallStrings.nullableCallString(new JSONObject().put("title", JSONObject.NULL), "title", "fallback"));
    assertNull(CallStrings.nullableCallString(new JSONObject().put("body", JSONObject.NULL), "body"));
    assertNull(CallStrings.nullableCallString(new JSONObject(), "body"));
    assertEquals("null", CallStrings.nullableCallString(new JSONObject().put("body", "null"), "body"));
    assertEquals("fallback", CallStrings.nullableCallString(new JSONObject().put("body", JSONObject.NULL), "body", "fallback"));
  }
}
