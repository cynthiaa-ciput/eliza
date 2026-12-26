package ai.eliza.plugins.filesystem;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class FilesPluginNameExplicitNullTest {
  @Test public void explicitNullNameIsEmpty() throws Exception {
    assertEquals("", FilesPlugin.nameOrEmpty(new JSONObject("{\"name\":null}")));
    assertEquals("", FilesPlugin.nameOrEmpty(new JSONObject("{}")));
    assertEquals("null", FilesPlugin.nameOrEmpty(new JSONObject("{\"name\":\"null\"}")));
    assertEquals("report", FilesPlugin.nameOrEmpty(new JSONObject("{\"name\":\"report\"}")));
  }
}
