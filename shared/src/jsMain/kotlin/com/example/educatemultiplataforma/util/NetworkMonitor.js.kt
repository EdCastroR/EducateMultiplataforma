package com.example.educatemultiplataforma.util

import kotlinx.browser.window

class JsNetworkMonitor : NetworkMonitor {
    override fun isOnline(): Boolean {
        return window.navigator.onLine
    }
}