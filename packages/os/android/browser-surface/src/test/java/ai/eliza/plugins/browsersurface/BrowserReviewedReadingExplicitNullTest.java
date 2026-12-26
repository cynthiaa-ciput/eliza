package ai.eliza.plugins.browsersurface;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;

public class BrowserReviewedReadingExplicitNullTest {
  @Test
  public void explicitNullIsAbsentNotTheWordNull() throws Exception {
    assertNull(BrowserReviewedReading.nullableCallString(new JSONObject().put("origin", JSONObject.NULL), "origin"));
    assertNull(BrowserReviewedReading.nullableCallString(new JSONObject(), "origin"));
    assertEquals("null", BrowserReviewedReading.nullableCallString(new JSONObject().put("origin", "null"), "origin"));
    assertNull(BrowserReviewedReading.nullableCallString(new JSONObject().put("ownerId", JSONObject.NULL), "ownerId"));
    assertNull(BrowserReviewedReading.nullableCallString(new JSONObject(), "ownerId"));
    assertEquals("null", BrowserReviewedReading.nullableCallString(new JSONObject().put("ownerId", "null"), "ownerId"));
    assertNull(BrowserReviewedReading.nullableCallString(new JSONObject().put("sessionId", JSONObject.NULL), "sessionId"));
    assertNull(BrowserReviewedReading.nullableCallString(new JSONObject(), "sessionId"));
    assertEquals("null", BrowserReviewedReading.nullableCallString(new JSONObject().put("sessionId", "null"), "sessionId"));
    assertNull(BrowserReviewedReading.nullableCallString(new JSONObject().put("execution", JSONObject.NULL), "execution"));
    assertNull(BrowserReviewedReading.nullableCallString(new JSONObject(), "execution"));
    assertEquals("null", BrowserReviewedReading.nullableCallString(new JSONObject().put("execution", "null"), "execution"));
    assertNull(BrowserReviewedReading.nullableCallString(new JSONObject().put("readingToken", JSONObject.NULL), "readingToken"));
    assertNull(BrowserReviewedReading.nullableCallString(new JSONObject(), "readingToken"));
    assertEquals("null", BrowserReviewedReading.nullableCallString(new JSONObject().put("readingToken", "null"), "readingToken"));
    assertNull(BrowserReviewedReading.nullableCallString(new JSONObject().put("requestId", JSONObject.NULL), "requestId"));
    assertNull(BrowserReviewedReading.nullableCallString(new JSONObject(), "requestId"));
    assertEquals("null", BrowserReviewedReading.nullableCallString(new JSONObject().put("requestId", "null"), "requestId"));
  }
}
