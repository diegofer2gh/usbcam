package com.die2ff.usbcam.update;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Unit tests for the pure logic of the updater (no Android APIs involved). */
public class ReleaseParserTest {

    private static final String RELEASE = "{"
            + "\"tag_name\":\"v1.2.0\","
            + "\"name\":\"USBCAM v1.2.0\","
            + "\"body\":\"## Changes\\n- **fixed** `crash` on boot\\n\","
            + "\"html_url\":\"https://github.com/diegofer2gh/usbcam/releases/tag/v1.2.0\","
            + "\"assets\":["
            + "{\"name\":\"USBCAM-v1.2.0.apk\",\"browser_download_url\":\"https://example.com/a.apk\",\"size\":1234}"
            + "]}";

    @Test
    public void parsesReleaseWithoutManifest() throws Exception {
        ReleaseParser.UpdateInfo info = ReleaseParser.parseLatestRelease(RELEASE);
        assertEquals(-1, info.versionCode);
        assertEquals("1.2.0", info.versionName);
        assertEquals("USBCAM v1.2.0", info.title);
        assertEquals("https://example.com/a.apk", info.apkUrl);
        assertEquals(1234L, info.apkSize);
        assertNull(info.sha256);
    }

    @Test
    public void comparesVersionsNumerically() {
        assertTrue(ReleaseParser.compareVersions("1.12", "1.11") > 0);
        assertTrue(ReleaseParser.compareVersions("1.2.1", "1.2") > 0);
        assertEquals(0, ReleaseParser.compareVersions("v1.3", "1.3"));
        assertTrue(ReleaseParser.compareVersions("1.10", "1.9") > 0);
        assertTrue(ReleaseParser.compareVersions("2", "10") < 0);
    }

    @Test
    public void decidesWhetherAReleaseIsNewer() throws Exception {
        ReleaseParser.UpdateInfo info = ReleaseParser.parseLatestRelease(RELEASE);
        assertTrue(ReleaseParser.isNewer(info, 50001, "1.0.1"));
        assertFalse(ReleaseParser.isNewer(info, 50001, "1.2.0"));
        assertFalse(ReleaseParser.isNewer(info, 50001, "1.3.0"));
    }

    @Test
    public void stripsMarkdownFromReleaseNotes() {
        String plain = ReleaseParser.plainNotes("## Changes\n- **fixed** `crash`\n\n\n");
        assertEquals("Changes\n• fixed crash", plain);
    }
}
