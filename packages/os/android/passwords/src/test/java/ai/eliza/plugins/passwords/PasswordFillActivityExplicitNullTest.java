package ai.eliza.plugins.passwords;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class PasswordFillActivityExplicitNullTest {
  @Test
  public void explicitNullUsernameIsNoUsername() throws Exception {
    assertEquals("", PasswordFillActivity.username(new JSONObject("{\"username\":null}")));
    assertEquals("", PasswordFillActivity.username(new JSONObject("{}")));
    assertEquals("han", PasswordFillActivity.username(new JSONObject("{\"username\":\"han\"}")));
  }
}
