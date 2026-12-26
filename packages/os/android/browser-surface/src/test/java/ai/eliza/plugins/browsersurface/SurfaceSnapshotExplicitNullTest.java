package ai.eliza.plugins.browsersurface;

import static org.junit.Assert.assertEquals;

import org.json.JSONObject;
import org.junit.Test;

public class SurfaceSnapshotExplicitNullTest {
  @Test public void explicitNullSnapshotIdIsNoSnapshot() throws Exception {
    org.junit.Assert.assertNull(SurfaceControlChannel.Companion.snapshotIdOf(
        new JSONObject("{\"snapshotId\":null}")));
    org.junit.Assert.assertNull(SurfaceControlChannel.Companion.snapshotIdOf(
        new JSONObject("{}")));
    assertEquals("s1", SurfaceControlChannel.Companion.snapshotIdOf(
        new JSONObject("{\"snapshotId\":\"s1\"}")));
  }
}
