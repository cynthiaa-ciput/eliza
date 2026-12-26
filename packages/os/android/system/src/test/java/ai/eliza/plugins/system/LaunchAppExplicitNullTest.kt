package ai.eliza.plugins.system

import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class LaunchAppExplicitNullTest {
    @Test
    fun explicitNullIsAbsentNotTheWordNull() {
        assertNull(nullableCallString(JSONObject().put("activityName", JSONObject.NULL), "activityName"));
        assertNull(nullableCallString(JSONObject(), "activityName"));
        assertEquals("null", nullableCallString(JSONObject().put("activityName", "null"), "activityName"));
        assertNull(nullableCallString(JSONObject().put("user", JSONObject.NULL), "user"));
        assertNull(nullableCallString(JSONObject(), "user"));
        assertEquals("null", nullableCallString(JSONObject().put("user", "null"), "user"));
        assertNull(nullableCallString(JSONObject().put("packageName", JSONObject.NULL), "packageName"));
        assertNull(nullableCallString(JSONObject(), "packageName"));
        assertEquals("null", nullableCallString(JSONObject().put("packageName", "null"), "packageName"));
    }
}
