package ai.eliza.plugins.signin;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class GoogleChallengeIdExplicitNullTest {
  @Test public void explicitNullChallengeIdIsNoChallenge() throws Exception {
    assertEquals("", GoogleSignIn.challengeId(new JSONObject("{\"challengeId\":null}")));
    assertEquals("", GoogleSignIn.challengeId(new JSONObject("{}")));
    assertEquals("ch-1", GoogleSignIn.challengeId(new JSONObject("{\"challengeId\":\"ch-1\"}")));
  }
}
