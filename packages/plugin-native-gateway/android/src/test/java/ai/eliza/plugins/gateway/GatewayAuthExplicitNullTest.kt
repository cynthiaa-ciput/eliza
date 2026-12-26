package ai.eliza.plugins.gateway

import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Test

class GatewayAuthExplicitNullTest {
    @Test
    fun explicitNullRoleAndScopeAreAbsent() {
        val auth = JSONObject("{\"role\":null,\"scopes\":[null,\"operator.admin\"]}")
        assertEquals("", GatewayPlugin.authRole(auth))
        assertEquals(listOf("operator.admin"), GatewayPlugin.authScopes(auth))
        assertEquals("operator", GatewayPlugin.authRole(JSONObject("{\"role\":\"operator\"}")))
    }
}
