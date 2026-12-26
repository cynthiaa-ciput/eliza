package ai.eliza.plugins.reminders;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;

public class ReminderFieldsExplicitNullTest {
  @Test
  public void explicitNullIsAbsentNotTheWordNull() throws Exception {
    assertNull(ReminderPlugin.nullableCallString(new JSONObject().put("id", JSONObject.NULL), "id"));
    assertNull(ReminderPlugin.nullableCallString(new JSONObject(), "id"));
    assertEquals("null", ReminderPlugin.nullableCallString(new JSONObject().put("id", "null"), "id"));
    assertNull(ReminderPlugin.nullableCallString(new JSONObject().put("title", JSONObject.NULL), "title"));
    assertNull(ReminderPlugin.nullableCallString(new JSONObject(), "title"));
    assertEquals("null", ReminderPlugin.nullableCallString(new JSONObject().put("title", "null"), "title"));
    assertNull(ReminderPlugin.nullableCallString(new JSONObject().put("body", JSONObject.NULL), "body"));
    assertNull(ReminderPlugin.nullableCallString(new JSONObject(), "body"));
    assertEquals("null", ReminderPlugin.nullableCallString(new JSONObject().put("body", "null"), "body"));
    assertNull(ReminderPlugin.nullableCallString(new JSONObject().put("token", JSONObject.NULL), "token"));
    assertNull(ReminderPlugin.nullableCallString(new JSONObject(), "token"));
    assertEquals("null", ReminderPlugin.nullableCallString(new JSONObject().put("token", "null"), "token"));
  }
}
