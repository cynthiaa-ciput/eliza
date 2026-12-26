package ai.eliza.plugins.securestore

import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class SecureStoreExplicitNullTest {
    @Test
    fun explicitNullIsAbsentNotTheWordNull() {
        assertNull(nullableCallString(JSONObject().put("key", JSONObject.NULL), "key"));
        assertNull(nullableCallString(JSONObject(), "key"));
        assertEquals("null", nullableCallString(JSONObject().put("key", "null"), "key"));
        assertNull(nullableCallString(JSONObject().put("value", JSONObject.NULL), "value"));
        assertNull(nullableCallString(JSONObject(), "value"));
        assertEquals("null", nullableCallString(JSONObject().put("value", "null"), "value"));
        assertNull(nullableCallString(JSONObject().put("expected", JSONObject.NULL), "expected"));
        assertNull(nullableCallString(JSONObject(), "expected"));
        assertEquals("null", nullableCallString(JSONObject().put("expected", "null"), "expected"));
    }
}
