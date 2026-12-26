package ai.eliza.plugins.location

import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class LocationWatchIdExplicitNullTest {
    @Test fun explicitNullWatchIdIsMissing() {
        assertNull(LocationPlugin.watchIdOrNull(JSONObject("{\"watchId\":null}")))
        assertNull(LocationPlugin.watchIdOrNull(JSONObject("{}")))
        assertEquals("null", LocationPlugin.watchIdOrNull(JSONObject("{\"watchId\":\"null\"}")))
        assertEquals("w1", LocationPlugin.watchIdOrNull(JSONObject("{\"watchId\":\"w1\"}")))
    }
}
