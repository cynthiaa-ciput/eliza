package ai.eliza.plugins.browsersurface

import org.json.JSONArray
import org.junit.Assert.assertEquals
import org.junit.Test

class DesiredSurfaceIdExplicitNullTest {
    @Test
    fun explicitNullDesiredIdIsNoSurface() {
        assertEquals("", desiredSurfaceId(JSONArray("[null]"), 0))
        assertEquals("surface-1", desiredSurfaceId(JSONArray("[\"surface-1\"]"), 0))
    }
}
