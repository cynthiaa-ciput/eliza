package ai.eliza.plugins.media;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;

public class SelectedDocumentExplicitNullTest {
  @Test
  public void explicitNullIsAbsentNotTheWordNull() throws Exception {
    assertNull(SelectedDocumentCalls.nullableCallString(new JSONObject().put("selectionId", JSONObject.NULL), "selectionId"));
    assertNull(SelectedDocumentCalls.nullableCallString(new JSONObject(), "selectionId"));
    assertEquals("null", SelectedDocumentCalls.nullableCallString(new JSONObject().put("selectionId", "null"), "selectionId"));
    assertNull(SelectedDocumentCalls.nullableCallString(new JSONObject().put("name", JSONObject.NULL), "name"));
    assertNull(SelectedDocumentCalls.nullableCallString(new JSONObject(), "name"));
    assertEquals("null", SelectedDocumentCalls.nullableCallString(new JSONObject().put("name", "null"), "name"));
  }
}
