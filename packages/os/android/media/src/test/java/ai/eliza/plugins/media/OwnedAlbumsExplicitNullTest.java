package ai.eliza.plugins.media;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class OwnedAlbumsExplicitNullTest {
  @Test public void explicitNullAlbumTextIsCorrupt() throws Exception {
    for (String field : new String[] {"id", "name", "revision", "identity"}) {
      try {
        OwnedAlbums.text(new JSONObject("{\"" + field + "\":null}"), field);
        throw new AssertionError("explicit null was accepted");
      } catch (org.json.JSONException expected) {
      }
      try {
        OwnedAlbums.text(new JSONObject("{}"), field);
        throw new AssertionError("absent field was accepted");
      } catch (org.json.JSONException expected) {
      }
    }
    assertEquals("Trips", OwnedAlbums.text(new JSONObject("{\"name\":\"Trips\"}"), "name"));
  }
}
