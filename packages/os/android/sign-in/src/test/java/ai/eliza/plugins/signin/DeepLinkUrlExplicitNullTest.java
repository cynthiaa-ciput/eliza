package ai.eliza.plugins.signin;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;

public class DeepLinkUrlExplicitNullTest {
  @Test
  public void explicitNullIsAbsentNotTheWordNull() throws Exception {
    assertNull(DeepLinksPlugin.nullableCallString(new JSONObject().put("url", JSONObject.NULL), "url"));
    assertNull(DeepLinksPlugin.nullableCallString(new JSONObject(), "url"));
    assertEquals("null", DeepLinksPlugin.nullableCallString(new JSONObject().put("url", "null"), "url"));
  }
}
