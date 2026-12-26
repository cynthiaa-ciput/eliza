package ai.eliza.plugins.signin;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class SignInServerClientIdExplicitNullTest {
  @Test public void explicitNullServerClientIdIsAbsent() throws Exception {
    assertEquals("", SignInReadiness.serverClientId(new JSONObject("{\"serverClientId\":null}")));
    assertEquals("", SignInReadiness.serverClientId(new JSONObject("{}")));
    assertEquals("abc.apps", SignInReadiness.serverClientId(
        new JSONObject("{\"serverClientId\":\"abc.apps\"}")));
  }
}
