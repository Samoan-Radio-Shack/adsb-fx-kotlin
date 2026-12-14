package org.tauasa.apps.adsb.ui

import kotlin.test.Test
import kotlin.test.assertTrue

class AppInfoTest {
    @Test
    fun versionComesFromTheBuild() {
        // A dotted number means Gradle filled in app.properties; "dev" or "${'$'}{...}" means it didn't.
        assertTrue(AppInfo.VERSION.matches(Regex("""\d+\.\d+\.\d+.*""")), "version was ${AppInfo.VERSION}")
    }
}
