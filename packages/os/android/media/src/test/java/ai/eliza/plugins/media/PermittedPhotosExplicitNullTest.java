package ai.eliza.plugins.media;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 35, manifest = Config.NONE)
public class PermittedPhotosExplicitNullTest {
  @Test
  public void explicitNullIsAbsentNotTheWordNull() throws Exception {
    assertNull(PermittedPhotosPlugin.nullableCallString(new JSONObject().put("kind", JSONObject.NULL), "kind"));
    assertNull(PermittedPhotosPlugin.nullableCallString(new JSONObject(), "kind"));
    assertEquals("null", PermittedPhotosPlugin.nullableCallString(new JSONObject().put("kind", "null"), "kind"));
    assertEquals("fallback", PermittedPhotosPlugin.nullableCallString(new JSONObject().put("kind", JSONObject.NULL), "kind", "fallback"));
    assertNull(PermittedPhotosPlugin.nullableCallString(new JSONObject().put("filter", JSONObject.NULL), "filter"));
    assertNull(PermittedPhotosPlugin.nullableCallString(new JSONObject(), "filter"));
    assertEquals("null", PermittedPhotosPlugin.nullableCallString(new JSONObject().put("filter", "null"), "filter"));
    assertEquals("fallback", PermittedPhotosPlugin.nullableCallString(new JSONObject().put("filter", JSONObject.NULL), "filter", "fallback"));
    assertNull(PermittedPhotosPlugin.nullableCallString(new JSONObject().put("query", JSONObject.NULL), "query"));
    assertNull(PermittedPhotosPlugin.nullableCallString(new JSONObject(), "query"));
    assertEquals("null", PermittedPhotosPlugin.nullableCallString(new JSONObject().put("query", "null"), "query"));
    assertEquals("fallback", PermittedPhotosPlugin.nullableCallString(new JSONObject().put("query", JSONObject.NULL), "query", "fallback"));
  }
}
