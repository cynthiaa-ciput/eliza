package ai.eliza.plugins.notifications;

import org.json.JSONObject;

/**
 * Reads a Capacitor call field as a string. Capacitor {@code PluginCall.getString} delegates to
 * Android {@code JSONObject.optString}, which reads an explicit JSON null as the word "null"
 * instead of the null/fallback an absent field gets; here absent and explicit-null fields are
 * both no value, and only a real string is a value.
 */
final class CallStrings {
  private CallStrings() {}

  static String nullableCallString(JSONObject data, String key) {
    Object value = data.opt(key);
    return value instanceof String ? (String) value : null;
  }

  static String nullableCallString(JSONObject data, String key, String fallback) {
    String value = nullableCallString(data, key);
    return value == null ? fallback : value;
  }
}
