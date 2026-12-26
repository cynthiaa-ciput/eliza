package ai.eliza.plugins.gateway

import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Test

class GatewayHandshakeErrorExplicitNullTest {
    @Test
    fun explicitNullMessageIsConnectionFailure() {
        assertEquals("Connection failed", GatewayPlugin.handshakeErrorMessage(JSONObject("{\"message\":null}")))
        assertEquals("Connection failed", GatewayPlugin.handshakeErrorMessage(null))
        assertEquals("denied", GatewayPlugin.handshakeErrorMessage(JSONObject("{\"message\":\"denied\"}")))
    }
}
