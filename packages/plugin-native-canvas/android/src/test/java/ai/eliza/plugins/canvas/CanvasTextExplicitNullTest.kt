package ai.eliza.plugins.canvas

import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Test

class CanvasTextExplicitNullTest {
    @Test
    fun explicitNullTextIsNoText() {
        assertEquals("", CanvasPlugin.canvasText(JSONObject("{\"text\":null}")))
        assertEquals("", CanvasPlugin.canvasText(JSONObject("{}")))
        assertEquals("hello", CanvasPlugin.canvasText(JSONObject("{\"text\":\"hello\"}")))
    }
}
