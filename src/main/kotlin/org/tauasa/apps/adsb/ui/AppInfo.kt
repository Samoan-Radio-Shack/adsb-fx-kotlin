package org.tauasa.apps.adsb.ui

import java.util.Properties

/** The app's name, version, license and project link. The version comes from build.gradle.kts, written into app.properties at build time. */
internal object AppInfo {
    const val NAME = "adsb-fx"
    const val DESCRIPTION = "1090 MHz ADS-B receiver"
    const val LICENSE = "MIT License"
    const val COPYRIGHT = "\u00A9 2026 Tauasa Timoteo"
    const val AUTHOR_URL = "https://tauasa.org/"
    const val REPO_URL = "https://github.com/Samoan-Radio-Shack/adsb-fx-kotlin"

    val VERSION: String = Properties().run {
        AppInfo::class.java.getResourceAsStream("/org/tauasa/apps/adsb/app.properties")?.use { load(it) }
        getProperty("version", "dev")
    }
}
