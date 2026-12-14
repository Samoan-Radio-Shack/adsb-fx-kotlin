package org.tauasa.apps.adsb.ui

import javafx.scene.image.Image
import javafx.stage.Stage
import java.awt.Taskbar
import javax.imageio.ImageIO

/**
 * The app's icon. The PNGs are rendered from icons/icon.svg.
 *
 * JavaFX's stage icons cover the title bar and taskbar on Windows and Linux. The
 * macOS Dock ignores them and shows the Java icon, so the Dock icon is set
 * through java.awt.Taskbar wherever the platform supports it.
 */
object AppIcon {
    private const val DIR = "/org/tauasa/apps/adsb/icons"
    private val SIZES = listOf(16, 32, 48, 64, 128, 256, 512)

    fun apply(stage: Stage) {
        SIZES.forEach { size ->
            AppIcon::class.java.getResource("$DIR/icon-$size.png")
                ?.let { stage.icons.add(Image(it.toExternalForm())) }
        }
        setDockIcon()
    }

    private fun setDockIcon() {
        try {
            if (!Taskbar.isTaskbarSupported()) return
            val taskbar = Taskbar.getTaskbar()
            if (!taskbar.isSupported(Taskbar.Feature.ICON_IMAGE)) return
            AppIcon::class.java.getResource("$DIR/icon-512.png")
                ?.let { taskbar.iconImage = ImageIO.read(it) }
        } catch (e: Exception) {
            // A headless or restricted environment: the stage icons still apply.
        }
    }
}
