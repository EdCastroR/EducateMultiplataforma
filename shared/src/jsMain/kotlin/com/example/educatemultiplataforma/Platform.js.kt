package com.example.educatemultiplataforma

import kotlinx.browser.window

actual fun openInBrowser(url: String) {
    window.open(url, "_blank")
}