package com.music.bitchord

import com.music.bitchord.data.AppUpdateChecker
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class UpdateAssetSelectionTest {

    private val release = Json.parseToJsonElement(
        """
        {"assets":[
          {"name":"BitChord-v1.9.1.apk","browser_download_url":"https://x/universal","state":"uploaded","digest":"sha256:${"a".repeat(64)}","size":100},
          {"name":"BitChord-v1.9.1_arm64-v8a.apk","browser_download_url":"https://x/arm64","state":"uploaded","digest":"sha256:${"b".repeat(64)}","size":70},
          {"name":"BitChord-v1.9.1_armeabi-v7a.apk","browser_download_url":"https://x/arm","state":"uploaded","digest":"sha256:${"c".repeat(64)}","size":60},
          {"name":"BitChordTV-v1.9.1.apk","browser_download_url":"https://x/tv","state":"uploaded","digest":"sha256:${"d".repeat(64)}","size":90}
        ]}
        """.trimIndent(),
    ).jsonObject

    @Test
    fun `the device ABI split wins over the universal APK`() {
        val asset = AppUpdateChecker.selectUpdateApk(release, listOf("arm64-v8a", "armeabi-v7a"), "BitChord-")
        assertEquals("BitChord-v1.9.1_arm64-v8a.apk", asset?.name)
        assertEquals("https://x/arm64", asset?.url)
        assertEquals("b".repeat(64), asset?.sha256)
        assertEquals(70L, asset?.size)
    }

    @Test
    fun `the universal APK is the fallback when no ABI matches`() {
        val asset = AppUpdateChecker.selectUpdateApk(release, listOf("x86_64"), "BitChord-")
        assertEquals("BitChord-v1.9.1.apk", asset?.name)
    }

    @Test
    fun `the TV APK is never selected by the phone prefix`() {
        val asset = AppUpdateChecker.selectUpdateApk(release, listOf("arm64-v8a"), "BitChord-")
        assertEquals("BitChord-v1.9.1_arm64-v8a.apk", asset?.name)
        assertNull(AppUpdateChecker.selectUpdateApk(release, emptyList(), "NoSuchPrefix-"))
    }

    @Test
    fun `a different or unreadable package is refused, never thrown`() {
        assertEquals(true, AppUpdateChecker.isExpectedPackage("com.music.bitchord", "com.music.bitchord"))
        // A dev build offered the release APK.
        assertEquals(false, AppUpdateChecker.isExpectedPackage("com.music.bitchord", "com.dev.bitchord"))
        assertEquals(false, AppUpdateChecker.isExpectedPackage(null, "com.music.bitchord"))
    }

    @Test
    fun `connect fork versions compare cleanly and select matching connect APKs`() {
        assertFalse(AppUpdateChecker.isNewer("1.10.1-connect", "1.10.1-connect"))
        assertTrue(AppUpdateChecker.isNewer("1.10.1-connect.2", "1.10.1-connect"))
        assertTrue(AppUpdateChecker.isNewer("1.10.2-connect", "1.10.1-connect"))
        assertFalse(AppUpdateChecker.isNewer("1.10.1-connect", "1.10.1-connect.2"))
        assertFalse(AppUpdateChecker.isNewer("1.10.1-connect", "1.10.2-connect"))
        assertTrue(AppUpdateChecker.isNewer("1.10.1-connect", "1.10.1-beta2"))
        assertTrue(AppUpdateChecker.isNewer("1.10.1", "1.10.1-beta2"))

        val connectRelease = Json.parseToJsonElement(
            """
            {"assets":[
              {"name":"BitChord-v1.10.1-connect.apk","browser_download_url":"https://x/prod-uni","state":"uploaded","digest":"sha256:${"a".repeat(64)}","size":100},
              {"name":"BitChord-v1.10.1-connect_arm64-v8a.apk","browser_download_url":"https://x/prod-arm64","state":"uploaded","digest":"sha256:${"b".repeat(64)}","size":70},
              {"name":"BitChordConnect-v1.10.1-connect.apk","browser_download_url":"https://x/sxs-uni","state":"uploaded","digest":"sha256:${"c".repeat(64)}","size":101},
              {"name":"BitChordConnect-v1.10.1-connect_arm64-v8a.apk","browser_download_url":"https://x/sxs-arm64","state":"uploaded","digest":"sha256:${"d".repeat(64)}","size":71},
              {"name":"BitChordTV-v1.10.1-connect.apk","browser_download_url":"https://x/tv-uni","state":"uploaded","digest":"sha256:${"e".repeat(64)}","size":90},
              {"name":"BitChordTV-v1.10.1-connect_arm64-v8a.apk","browser_download_url":"https://x/tv-arm64","state":"uploaded","digest":"sha256:${"f".repeat(64)}","size":65},
              {"name":"BitChordTVConnect-v1.10.1-connect.apk","browser_download_url":"https://x/tv-sxs-uni","state":"uploaded","digest":"sha256:${"1".repeat(64)}","size":91},
              {"name":"BitChordTVConnect-v1.10.1-connect_arm64-v8a.apk","browser_download_url":"https://x/tv-sxs-arm64","state":"uploaded","digest":"sha256:${"2".repeat(64)}","size":66}
            ]}
            """.trimIndent(),
        ).jsonObject
        assertEquals(
            "BitChord-v1.10.1-connect_arm64-v8a.apk",
            AppUpdateChecker.selectUpdateApk(connectRelease, listOf("arm64-v8a"), "BitChord-")?.name,
        )
        assertEquals(
            "BitChord-v1.10.1-connect.apk",
            AppUpdateChecker.selectUpdateApk(connectRelease, listOf("x86_64"), "BitChord-")?.name,
        )
        assertEquals(
            "BitChordConnect-v1.10.1-connect_arm64-v8a.apk",
            AppUpdateChecker.selectUpdateApk(connectRelease, listOf("arm64-v8a"), "BitChordConnect-")?.name,
        )
        assertEquals(
            "BitChordConnect-v1.10.1-connect.apk",
            AppUpdateChecker.selectUpdateApk(connectRelease, listOf("x86_64"), "BitChordConnect-")?.name,
        )
        assertEquals(
            "BitChordTV-v1.10.1-connect_arm64-v8a.apk",
            AppUpdateChecker.selectUpdateApk(connectRelease, listOf("arm64-v8a"), "BitChordTV-")?.name,
        )
        assertEquals(
            "BitChordTVConnect-v1.10.1-connect_arm64-v8a.apk",
            AppUpdateChecker.selectUpdateApk(connectRelease, listOf("arm64-v8a"), "BitChordTVConnect-")?.name,
        )
    }
}
