package ai.eliza.plugins.actionjournal.deletion;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;
public class DeferredDeletionOriginExplicitNullTest {
  @Test
  public void explicitNullIsAbsentNotTheWordNull() throws Exception {
    assertNull(DeferredDeletionCoordinator.nullableString(new JSONObject().put("occurrenceId", JSONObject.NULL), "occurrenceId", null));
    assertNull(DeferredDeletionCoordinator.nullableString(new JSONObject(), "occurrenceId", null));
    assertEquals("null", DeferredDeletionCoordinator.nullableString(new JSONObject().put("occurrenceId", "null"), "occurrenceId", null));
    assertEquals("", DeferredDeletionCoordinator.nullableString(new JSONObject().put("occurrenceId", JSONObject.NULL), "occurrenceId", ""));
    assertNull(DeferredDeletionCoordinator.nullableString(new JSONObject().put("status", JSONObject.NULL), "status", null));
    assertNull(DeferredDeletionCoordinator.nullableString(new JSONObject(), "status", null));
    assertEquals("null", DeferredDeletionCoordinator.nullableString(new JSONObject().put("status", "null"), "status", null));
    assertEquals("", DeferredDeletionCoordinator.nullableString(new JSONObject().put("status", JSONObject.NULL), "status", ""));
    assertNull(DeferredDeletionCoordinator.nullableString(new JSONObject().put("phase", JSONObject.NULL), "phase", null));
    assertNull(DeferredDeletionCoordinator.nullableString(new JSONObject(), "phase", null));
    assertEquals("null", DeferredDeletionCoordinator.nullableString(new JSONObject().put("phase", "null"), "phase", null));
    assertEquals("", DeferredDeletionCoordinator.nullableString(new JSONObject().put("phase", JSONObject.NULL), "phase", ""));
  }
}
