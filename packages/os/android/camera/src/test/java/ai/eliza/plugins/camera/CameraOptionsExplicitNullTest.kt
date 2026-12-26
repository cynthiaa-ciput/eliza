package ai.eliza.plugins.camera

import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class CameraOptionsExplicitNullTest {
    @Test
    fun explicitNullIsAbsentNotTheWordNull() {
        assertNull(nullableCallString(JSONObject().put("direction", JSONObject.NULL), "direction"));
        assertNull(nullableCallString(JSONObject(), "direction"));
        assertEquals("null", nullableCallString(JSONObject().put("direction", "null"), "direction"));
        assertNull(nullableCallString(JSONObject().put("quality", JSONObject.NULL), "quality"));
        assertNull(nullableCallString(JSONObject(), "quality"));
        assertEquals("null", nullableCallString(JSONObject().put("quality", "null"), "quality"));
        assertNull(nullableCallString(JSONObject().put("format", JSONObject.NULL), "format"));
        assertNull(nullableCallString(JSONObject(), "format"));
        assertEquals("null", nullableCallString(JSONObject().put("format", "null"), "format"));
        assertNull(nullableCallString(JSONObject().put("deviceId", JSONObject.NULL), "deviceId"));
        assertNull(nullableCallString(JSONObject(), "deviceId"));
        assertEquals("null", nullableCallString(JSONObject().put("deviceId", "null"), "deviceId"));
    }
}
