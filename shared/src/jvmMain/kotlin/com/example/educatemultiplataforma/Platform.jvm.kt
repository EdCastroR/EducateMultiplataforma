package com.example.educatemultiplataforma

import java.awt.Desktop
import java.net.URI

actual fun openInBrowser(url: String) {
    try {
        Desktop.getDesktop().browse(URI(url))
    } catch (_: Exception) { }
}
