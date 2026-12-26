package ai.eliza.plugins.securestore.nativeonly;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;

public class CloudDeviceAccountReplacesExplicitNullTest {
  @Test
  public void explicitNullReplacesIsNoReplacedCredential() throws Exception {
    assertNull(CloudDeviceAccount.replacesOf(new JSONObject("{\"replaces\":null}")));
  }

  @Test
  public void absentAndRealReplacesAreUnchanged() throws Exception {
    assertNull(CloudDeviceAccount.replacesOf(new JSONObject("{}")));
    assertEquals("tok123", CloudDeviceAccount.replacesOf(new JSONObject("{\"replaces\":\"tok123\"}")));
  }
}
