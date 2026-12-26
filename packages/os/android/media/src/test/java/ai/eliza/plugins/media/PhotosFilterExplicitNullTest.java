package ai.eliza.plugins.media;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;

public class PhotosFilterExplicitNullTest {
  @Test
  public void explicitNullIsAbsentNotTheWordNull() throws Exception {
    assertNull(PhotosPlugin.nullableCallString(new JSONObject().put("filter", JSONObject.NULL), "filter"));
    assertNull(PhotosPlugin.nullableCallString(new JSONObject(), "filter"));
    assertEquals("null", PhotosPlugin.nullableCallString(new JSONObject().put("filter", "null"), "filter"));
    assertNull(PhotosPlugin.nullableCallString(new JSONObject().put("sessionId", JSONObject.NULL), "sessionId"));
    assertNull(PhotosPlugin.nullableCallString(new JSONObject(), "sessionId"));
    assertEquals("null", PhotosPlugin.nullableCallString(new JSONObject().put("sessionId", "null"), "sessionId"));
    assertNull(PhotosPlugin.nullableCallString(new JSONObject().put("id", JSONObject.NULL), "id"));
    assertNull(PhotosPlugin.nullableCallString(new JSONObject(), "id"));
    assertEquals("null", PhotosPlugin.nullableCallString(new JSONObject().put("id", "null"), "id"));
  }
}
