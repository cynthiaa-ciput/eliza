package ai.eliza.plugins.securestore.nativeonly;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;

public class CloudDeviceDutyLeaseExplicitNullTest {
  @Test
  public void explicitNullDutyLeaseIsNoLease() throws Exception {
    assertNull(CloudDeviceAccount.dutyLease(new JSONObject("{\"lease\":null}")));
    assertNull(CloudDeviceAccount.dutyLease(new JSONObject("{}")));
    assertEquals("eliza_lease_refresh_x", CloudDeviceAccount.dutyLease(new JSONObject("{\"lease\":\"eliza_lease_refresh_x\"}")));
  }
}
