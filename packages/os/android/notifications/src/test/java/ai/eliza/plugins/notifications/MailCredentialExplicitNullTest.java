package ai.eliza.plugins.notifications;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.json.JSONObject;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;

@RunWith(RobolectricTestRunner.class)
@Config(sdk = 35, manifest = Config.NONE)
public class MailCredentialExplicitNullTest {
  @Test
  public void explicitNullIsAbsentNotTheWordNull() throws Exception {
    assertNull(MailBackgroundDelivery.nullableString(new JSONObject().put("credentialId", JSONObject.NULL), "credentialId", null));
    assertNull(MailBackgroundDelivery.nullableString(new JSONObject(), "credentialId", null));
    assertEquals("null", MailBackgroundDelivery.nullableString(new JSONObject().put("credentialId", "null"), "credentialId", null));
    assertEquals("", MailBackgroundDelivery.nullableString(new JSONObject().put("credentialId", JSONObject.NULL), "credentialId", ""));
    assertNull(MailBackgroundDelivery.nullableString(new JSONObject().put("userId", JSONObject.NULL), "userId", null));
    assertNull(MailBackgroundDelivery.nullableString(new JSONObject(), "userId", null));
    assertEquals("null", MailBackgroundDelivery.nullableString(new JSONObject().put("userId", "null"), "userId", null));
    assertEquals("", MailBackgroundDelivery.nullableString(new JSONObject().put("userId", JSONObject.NULL), "userId", ""));
    assertNull(MailBackgroundDelivery.nullableString(new JSONObject().put("organizationId", JSONObject.NULL), "organizationId", null));
    assertNull(MailBackgroundDelivery.nullableString(new JSONObject(), "organizationId", null));
    assertEquals("null", MailBackgroundDelivery.nullableString(new JSONObject().put("organizationId", "null"), "organizationId", null));
    assertEquals("", MailBackgroundDelivery.nullableString(new JSONObject().put("organizationId", JSONObject.NULL), "organizationId", ""));
  }
}
