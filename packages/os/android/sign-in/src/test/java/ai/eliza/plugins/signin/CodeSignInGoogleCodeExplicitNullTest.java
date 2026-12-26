package ai.eliza.plugins.signin;

import static org.junit.Assert.assertTrue;

import org.json.JSONObject;
import org.junit.Test;

public class CodeSignInGoogleCodeExplicitNullTest {
  private static CodeSignIn.Checked checked(String code) throws Exception {
    JSONObject body =
        new JSONObject(
            "{\"status\":\"signed_in\""
                + code
                + ",\"user\":{\"id\":\"u1\"},\"organizationId\":\"o1\",\"expiresAt\":2000}");
    return CodeSignIn.checkedGoogle(new CodeSignIn.Answer(200, body, null), "state", "verifier", 1000);
  }

  @Test
  public void explicitNullCodeMintsNoKey() throws Exception {
    assertTrue(checked(",\"code\":null") instanceof CodeSignIn.Checked.NotChecked);
  }

  @Test
  public void absentAndRealCodesAreUnchanged() throws Exception {
    assertTrue(checked("") instanceof CodeSignIn.Checked.NotChecked);
    assertTrue(checked(",\"code\":\"abc\"") instanceof CodeSignIn.Checked.KeyMinted);
  }
}
