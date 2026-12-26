package ai.eliza.plugins.passwords;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import ai.eliza.plugins.securestore.nativeonly.KnownSecretRedactor;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.junit.Test;

public class KnownSecretRedactorExplicitNullTest {
  @Test
  public void explicitNullSecretFieldsCollectNothing() throws Exception {
    List<String> out = new ArrayList<>();
    KnownSecretRedactor.extractPasswordVaultSecrets(
        new JSONArray("[{\"password\":null,\"totp\":null,\"notes\":null}]"), out);
    KnownSecretRedactor.extractCardVaultSecrets(
        new JSONArray("[{\"cardNumber\":null,\"cvv\":null,\"recoveryCodes\":[null]}]"), out);
    assertTrue(out.isEmpty());
  }

  @Test
  public void absentAndRealSecretsAreUnchanged() throws Exception {
    List<String> out = new ArrayList<>();
    KnownSecretRedactor.extractPasswordVaultSecrets(new JSONArray("[{}]"), out);
    assertTrue(out.isEmpty());
    KnownSecretRedactor.extractPasswordVaultSecrets(
        new JSONArray("[{\"password\":\"hunter2\"}]"), out);
    assertEquals(List.of("hunter2"), out);
  }
}
