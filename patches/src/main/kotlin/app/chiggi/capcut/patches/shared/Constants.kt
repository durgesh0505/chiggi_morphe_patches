package app.chiggi.capcut.patches.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

object Constants {
    // CapCut (com.lemon.lvoverseas) phone build, single merged APK (arm64-v8a, 34 dex, no PairIP),
    // pinned to 20.7.0 (versionCode 20701600). Obfuscated names were verified against full smali;
    // every hook targets a non-native Java method.
    const val CAPCUT_PACKAGE_NAME = "com.lemon.lvoverseas"

    val COMPATIBILITY_CAPCUT = Compatibility(
        name = "CapCut",
        packageName = CAPCUT_PACKAGE_NAME,
        apkFileType = ApkFileType.APK,
        appIconColor = 0x000000, // fallback tint; Manager extracts the real icon
        targets = listOf(
            AppTarget(
                version = "20.7.0",
                minSdk = 23,
            ),
        ),
    )
}
