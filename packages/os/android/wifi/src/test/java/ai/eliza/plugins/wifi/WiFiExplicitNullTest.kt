package ai.eliza.plugins.wifi

import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class WiFiExplicitNullTest {
    @Test
    fun explicitNullIsAbsentNotTheWordNull() {
        assertNull(nullableCallString(JSONObject().put("ssid", JSONObject.NULL), "ssid"));
        assertNull(nullableCallString(JSONObject(), "ssid"));
        assertEquals("null", nullableCallString(JSONObject().put("ssid", "null"), "ssid"));
        assertNull(nullableCallString(JSONObject().put("password", JSONObject.NULL), "password"));
        assertNull(nullableCallString(JSONObject(), "password"));
        assertEquals("null", nullableCallString(JSONObject().put("password", "null"), "password"));
        assertNull(nullableCallString(JSONObject().put("security", JSONObject.NULL), "security"));
        assertNull(nullableCallString(JSONObject(), "security"));
        assertEquals("null", nullableCallString(JSONObject().put("security", "null"), "security"));
    }
}
