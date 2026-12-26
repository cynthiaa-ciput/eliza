package ai.eliza.plugins.securestore.nativeonly;

import static org.junit.Assert.assertEquals;

import java.util.List;
import org.json.JSONObject;
import org.junit.Test;

public class PasswordVaultStoreExplicitNullTest {
  @Test
  public void explicitNullOriginAndLabelAreAbsentNotTheWordNull() throws Exception {
    JSONObject item = new JSONObject("{\"origin\":null,\"label\":null}");
    assertEquals("", PasswordVaultStore.textField(item, "origin"));
    assertEquals("", PasswordVaultStore.textField(item, "label"));
    assertEquals(List.of(), PasswordVaultStore.bindings(item));
  }

  @Test
  public void absentAndRealOriginAndLabelAreUnchanged() throws Exception {
    assertEquals(List.of(), PasswordVaultStore.bindings(new JSONObject("{}")));
    JSONObject item = new JSONObject("{\"origin\":\"https://example.com\",\"label\":\"Mail\"}");
    assertEquals(List.of("https://example.com"), PasswordVaultStore.bindings(item));
    assertEquals("Mail", PasswordVaultStore.textField(item, "label"));
  }
}
