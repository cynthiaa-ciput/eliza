package ai.eliza.plugins.contacts;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class AddressBookQueryExplicitNullTest {
  @Test public void explicitNullQueryIsEmpty() throws Exception {
    assertEquals("", AddressBookPlugin.queryOrEmpty(new JSONObject("{\"query\":null}")));
    assertEquals("", AddressBookPlugin.queryOrEmpty(new JSONObject("{}")));
    assertEquals("null", AddressBookPlugin.queryOrEmpty(new JSONObject("{\"query\":\"null\"}")));
    assertEquals("ana", AddressBookPlugin.queryOrEmpty(new JSONObject("{\"query\":\"ana\"}")));
  }
}
