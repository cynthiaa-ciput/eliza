package ai.eliza.plugins.browsersurface

import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Test

class SurfaceControlChannelExplicitNullTest {
    @Test
    fun explicitNullDocumentIdIsNoDocument() {
        assertEquals("", SurfaceControlChannel.documentIdOf(JSONObject("{\"documentId\":null}")))
        assertEquals("", SurfaceControlChannel.documentIdOf(JSONObject("{}")))
        assertEquals("doc-1", SurfaceControlChannel.documentIdOf(JSONObject("{\"documentId\":\"doc-1\"}")))
    }
}
