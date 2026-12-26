package ai.eliza.plugins.media;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class OwnedPhotoEditsExplicitNullTest {
  @Test
  public void explicitNullEditIdentityIsAbsent() throws Exception {
    JSONObject previous = new JSONObject("{\"filter\":null,\"cropRect\":null}");
    assertEquals("none", OwnedPhotoEdits.previousFilter(previous));
    assertEquals("", OwnedPhotoEdits.previousCropRect(previous));
    assertEquals("sepia", OwnedPhotoEdits.previousFilter(new JSONObject("{\"filter\":\"sepia\"}")));
  }
}
