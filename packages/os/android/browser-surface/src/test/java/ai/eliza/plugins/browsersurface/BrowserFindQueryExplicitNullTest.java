package ai.eliza.plugins.browsersurface;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;

public class BrowserFindQueryExplicitNullTest {
  @Test
  public void explicitNullIsAbsentNotTheWordNull() throws Exception {
    assertNull(BrowserTabHostPlugin.nullableCallString(new JSONObject().put("query", JSONObject.NULL), "query"));
    assertNull(BrowserTabHostPlugin.nullableCallString(new JSONObject(), "query"));
    assertEquals("null", BrowserTabHostPlugin.nullableCallString(new JSONObject().put("query", "null"), "query"));
    assertNull(BrowserTabHostPlugin.nullableCallString(new JSONObject().put("session", JSONObject.NULL), "session"));
    assertNull(BrowserTabHostPlugin.nullableCallString(new JSONObject(), "session"));
    assertEquals("null", BrowserTabHostPlugin.nullableCallString(new JSONObject().put("session", "null"), "session"));
    assertNull(BrowserTabHostPlugin.nullableCallString(new JSONObject().put("id", JSONObject.NULL), "id"));
    assertNull(BrowserTabHostPlugin.nullableCallString(new JSONObject(), "id"));
    assertEquals("null", BrowserTabHostPlugin.nullableCallString(new JSONObject().put("id", "null"), "id"));
  }
}
