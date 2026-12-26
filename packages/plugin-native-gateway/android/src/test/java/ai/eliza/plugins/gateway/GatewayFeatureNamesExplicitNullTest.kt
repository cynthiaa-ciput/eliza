package ai.eliza.plugins.gateway

import org.json.JSONArray
import org.junit.Assert.assertEquals
import org.junit.Test

class GatewayFeatureNamesExplicitNullTest {
    @Test
    fun explicitNullEntriesAreNoNameNotTheWordNull() {
        assertEquals(listOf("chat"), GatewayPlugin.featureNames(JSONArray("[null,\"chat\"]")))
        assertEquals(emptyList<String>(), GatewayPlugin.featureNames(JSONArray("[null]")))
    }

    @Test
    fun absentAndRealNamesAreUnchanged() {
        assertEquals(emptyList<String>(), GatewayPlugin.featureNames(null))
        assertEquals(listOf("chat", "ping"), GatewayPlugin.featureNames(JSONArray("[\"chat\",\"ping\"]")))
    }
}
