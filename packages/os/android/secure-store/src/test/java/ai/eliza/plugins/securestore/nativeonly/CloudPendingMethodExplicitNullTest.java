package ai.eliza.plugins.securestore.nativeonly;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;

public class CloudPendingMethodExplicitNullTest {
  @Test public void explicitNullPendingMethodIsBrowser() throws Exception {
    assertEquals("browser", CloudDeviceAccount.pendingMethod(new JSONObject("{\"method\":null}")));
    assertEquals("browser", CloudDeviceAccount.pendingMethod(new JSONObject("{}")));
    assertEquals("google", CloudDeviceAccount.pendingMethod(new JSONObject("{\"method\":\"google\"}")));
  }
}
