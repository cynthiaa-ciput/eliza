package ai.eliza.plugins.websiteblocker

import org.json.JSONArray
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class WebsiteBlockerExplicitNullTest {
    @Test
    fun explicitNullWebsiteIsNoWebsite() {
        assertNull(WebsiteBlockerPlugin.explicitWebsiteValue(JSONArray("[null]"), 0))
        assertEquals("example.com", WebsiteBlockerPlugin.explicitWebsiteValue(JSONArray("[\"example.com\"]"), 0))
    }
}
