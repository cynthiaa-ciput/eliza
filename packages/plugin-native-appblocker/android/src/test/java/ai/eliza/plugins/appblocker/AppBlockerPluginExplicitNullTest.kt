package ai.eliza.plugins.appblocker

import org.json.JSONArray
import org.junit.Assert.assertEquals
import org.junit.Test

class AppBlockerPluginExplicitNullTest {
    @Test
    fun explicitNullPackageNameBlocksNoApp() {
        assertEquals(emptyList<String>(), AppBlockerPlugin.normalizedPackageNames(JSONArray("[null]")))
        assertEquals(listOf("com.example.app"),
            AppBlockerPlugin.normalizedPackageNames(JSONArray("[null,\" com.example.app \"]")))
        assertEquals(emptyList<String>(), AppBlockerPlugin.normalizedPackageNames(null))
    }
}
