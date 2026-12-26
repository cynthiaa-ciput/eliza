package ai.eliza.plugins.securestore.nativeonly;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;

public class CloudPasswordBackupGrantExplicitNullTest {
  private static PasswordBackupApproval.Grant grant(String scopeOwner) throws Exception {
    JSONObject output =
        new JSONObject(
            "{\"code\":\"c1\"" + scopeOwner + ",\"organizationId\":\"o1\",\"revision\":\"r1\",\"present\":true}");
    return CloudPasswordBackup.grantOf(output);
  }

  @Test
  public void explicitNullScopeAndOwnerAreAbsent() throws Exception {
    PasswordBackupApproval.Grant grant = grant(",\"scope\":null,\"ownerId\":null");
    assertNull(grant.scope());
    assertNull(grant.ownerId());
  }

  @Test
  public void absentAndRealScopeAndOwnerAreUnchanged() throws Exception {
    assertNull(grant("").scope());
    assertNull(grant("").ownerId());
    PasswordBackupApproval.Grant grant = grant(",\"scope\":\"s1\",\"ownerId\":\"u1\"");
    assertEquals("s1", grant.scope());
    assertEquals("u1", grant.ownerId());
  }
}
