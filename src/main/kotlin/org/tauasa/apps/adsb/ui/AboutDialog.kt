package org.tauasa.apps.adsb.ui

import javafx.application.HostServices
import javafx.geometry.Insets
import javafx.geometry.Pos
import javafx.scene.Scene
import javafx.scene.control.Button
import javafx.scene.control.Hyperlink
import javafx.scene.control.Label
import javafx.scene.control.Tooltip
import javafx.scene.image.Image
import javafx.scene.image.ImageView
import javafx.scene.layout.VBox
import javafx.stage.Modality
import javafx.stage.Stage
import javafx.stage.Window

/** Help > About: the icon, name, version, license, copyright and project link, in a modal window. */
internal object AboutDialog {
    fun show(owner: Window, hostServices: HostServices) {
        val dialog = Stage().apply {
            initOwner(owner)
            initModality(Modality.APPLICATION_MODAL)
            isResizable = false
            title = "About ${AppInfo.NAME}"
            (owner as? Stage)?.let { icons.setAll(it.icons) }
        }

        val icon = ImageView(Image(AboutDialog::class.java.getResource("/org/tauasa/apps/adsb/icons/icon-256.png")!!.toExternalForm())).apply {
            fitWidth = 96.0
            fitHeight = 96.0
            isSmooth = true
        }
        val link = Hyperlink("GitHub project").apply {
            styleClass.add("about-link")
            tooltip = Tooltip(AppInfo.REPO_URL)
            setOnAction { hostServices.showDocument(AppInfo.REPO_URL) }
        }
        val close = Button("Close").apply {
            isDefaultButton = true
            isCancelButton = true   // Esc closes it too
            setOnAction { dialog.close() }
        }
        val root = VBox(
            6.0,
            icon,
            Label(AppInfo.NAME).apply { styleClass.add("about-name") },
            Label("Version ${AppInfo.VERSION}").apply { styleClass.add("about-version") },
            Label(AppInfo.DESCRIPTION).apply { styleClass.add("about-text") },
            Label(AppInfo.LICENSE).apply { styleClass.add("about-text") },
            Hyperlink(AppInfo.COPYRIGHT).apply {
                styleClass.add("about-link")
                tooltip = Tooltip(AppInfo.AUTHOR_URL)
                setOnAction { hostServices.showDocument(AppInfo.AUTHOR_URL) }
            },
            link,
            close,
        ).apply {
            styleClass.add("about-pane")
            alignment = Pos.TOP_CENTER
        }
        VBox.setMargin(icon, Insets(0.0, 0.0, 8.0, 0.0))
        VBox.setMargin(close, Insets(14.0, 0.0, 0.0, 0.0))

        dialog.scene = Scene(root).apply {
            stylesheets.addAll(owner.scene.stylesheets)
        }
        dialog.showAndWait()
    }
}
