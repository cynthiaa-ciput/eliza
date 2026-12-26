package ai.eliza.plugins.media;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class RecordingStoreReceiptExplicitNullTest {
  @Test
  public void explicitNullReceiptIsUnknownNotTheWordNull() throws Exception {
    assertEquals("unknown", RecordingStore.receiptStatus(new JSONObject("{\"op\":null}"), "op"));
  }

  @Test
  public void absentAndRealReceiptsAreUnchanged() throws Exception {
    assertEquals("unknown", RecordingStore.receiptStatus(new JSONObject("{}"), "op"));
    assertEquals("unknown", RecordingStore.receiptStatus(null, "op"));
    assertEquals("removed", RecordingStore.receiptStatus(new JSONObject("{\"op\":\"removed\"}"), "op"));
  }
}
