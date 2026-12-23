package com.die2ff.usbcam.update;

import org.json.JSONArray;
import org.json.JSONObject;

/**
 * Release metadata coming from the GitHub REST API plus the optional {@code update.json}
 * asset attached to every release of this fork:
 *
 * <pre>{"versionCode":50002,"versionName":"1.0.2","apk":"USBCAM-v1.0.2.apk","sha256":"…","minSdk":21}</pre>
 *
 * <p>Pure parsing and comparison logic, kept free of Android APIs so it is unit-testable.
 */
public final class ReleaseParser {

    /** What the app needs to know about a newer release published on GitHub. */
    public static final class UpdateInfo {
        /** From update.json; -1 when the release has no manifest (then versionName is compared). */
        public final int versionCode;
        public final String versionName;
        public final String title;
        public final String notes;
        public final String apkUrl;
        public final long apkSize;
        /** Lower-case hex SHA-256 of the APK, or null when the release has no manifest. */
        public final String sha256;
        public final int minSdk;
        public final String pageUrl;

        public UpdateInfo(int versionCode, String versionName, String title, String notes,
                          String apkUrl, long apkSize, String sha256, int minSdk, String pageUrl) {
            this.versionCode = versionCode;
            this.versionName = versionName;
            this.title = title;
            this.notes = notes;
            this.apkUrl = apkUrl;
            this.apkSize = apkSize;
            this.sha256 = sha256;
            this.minSdk = minSdk;
            this.pageUrl = pageUrl;
        }
    }

    private static final class Asset {
        final String name;
        final String url;
        final long size;

        Asset(String name, String url, long size) {
            this.name = name;
            this.url = url;
            this.size = size;
        }
    }

    private ReleaseParser() {
    }

    /** Reads the "latest release" payload of {@code /repos/{owner}/{repo}/releases/latest}. */
    public static UpdateInfo parseLatestRelease(String json) throws Exception {
        JSONObject release = new JSONObject(json);
        JSONArray assetsJson = release.optJSONArray("assets");
        Asset apkAsset = null;
        Asset manifestAsset = null;
        if (assetsJson != null) {
            for (int i = 0; i < assetsJson.length(); i++) {
                JSONObject asset = assetsJson.getJSONObject(i);
                Asset parsed = new Asset(
                        asset.optString("name"),
                        asset.optString("browser_download_url"),
                        asset.optLong("size", -1L));
                if (parsed.name.endsWith(".apk")) {
                    apkAsset = parsed;
                } else if ("update.json".equals(parsed.name)) {
                    manifestAsset = parsed;
                }
            }
        }
        String tag = release.optString("tag_name");
        String title = release.optString("name");
        String pageUrl = release.optString("html_url");
        String notes = release.optString("body");
        if (title.isEmpty()) {
            title = tag;
        }

        int versionCode = -1;
        String versionName = null;
        String sha256 = null;
        int minSdk = 0;
        if (manifestAsset != null) {
            // The manifest is optional; an unreadable one must not hide the release.
            String manifest = Http.fetchText(manifestAsset.url);
            if (manifest != null) {
                JSONObject o = new JSONObject(manifest);
                versionCode = o.optInt("versionCode", -1);
                versionName = o.optString("versionName", "").isEmpty() ? null
                        : o.optString("versionName");
                sha256 = o.optString("sha256", "").isEmpty() ? null
                        : o.optString("sha256").toLowerCase(java.util.Locale.US);
                minSdk = o.optInt("minSdk", 0);
                String manifestApk = o.optString("apk", "");
                if (!manifestApk.isEmpty()) {
                    Asset named = findAsset(assetsJson, manifestApk);
                    if (named != null) {
                        apkAsset = named;
                    }
                }
            }
        }
        if (apkAsset == null) {
            return null;
        }
        if (versionName == null) {
            versionName = tag.startsWith("v") || tag.startsWith("V") ? tag.substring(1) : tag;
        }
        return new UpdateInfo(versionCode, versionName, title, notes,
                apkAsset.url, apkAsset.size, sha256, minSdk, pageUrl);
    }

    private static Asset findAsset(JSONArray assetsJson, String name) throws Exception {
        if (assetsJson == null) {
            return null;
        }
        for (int i = 0; i < assetsJson.length(); i++) {
            JSONObject asset = assetsJson.getJSONObject(i);
            if (name.equals(asset.optString("name"))) {
                return new Asset(name, asset.optString("browser_download_url"),
                        asset.optLong("size", -1L));
            }
        }
        return null;
    }

    public static boolean isNewer(UpdateInfo info, int currentCode, String currentName) {
        if (info.versionCode > 0) {
            return info.versionCode > currentCode;
        }
        return compareVersions(info.versionName, currentName) > 0;
    }

    /** Numeric, segment-wise comparison: "1.12" &gt; "1.11", "1.2.1" &gt; "1.2", "v1.3" == "1.3". */
    public static int compareVersions(String a, String b) {
        long[] pa = segments(a);
        long[] pb = segments(b);
        int count = Math.max(pa.length, pb.length);
        for (int i = 0; i < count; i++) {
            long left = i < pa.length ? pa[i] : 0L;
            long right = i < pb.length ? pb[i] : 0L;
            if (left != right) {
                return left < right ? -1 : 1;
            }
        }
        return 0;
    }

    private static long[] segments(String version) {
        String[] parts = version.split("\\D+");
        int count = 0;
        long[] values = new long[parts.length];
        for (String part : parts) {
            if (part.isEmpty()) {
                continue;
            }
            try {
                values[count++] = Long.parseLong(part);
            } catch (NumberFormatException ignored) {
                // A non-numeric segment (e.g. "beta") compares as zero.
            }
        }
        long[] trimmed = new long[count];
        System.arraycopy(values, 0, trimmed, 0, count);
        return trimmed;
    }

    /** Release notes are Markdown on GitHub; show them as readable plain text. */
    public static String plainNotes(String markdown) {
        if (markdown == null) {
            return "";
        }
        String[] lines = markdown.split("\n", -1);
        StringBuilder out = new StringBuilder();
        for (String line : lines) {
            String cleaned = line.replaceAll("^\\s*#{1,6}\\s*", "")
                    .replaceAll("^(\\s*)[-*]\\s+", "$1• ")
                    .replace("**", "")
                    .replace("`", "");
            out.append(cleaned).append('\n');
        }
        return out.toString().replaceAll("\n{3,}", "\n\n").trim();
    }
}
