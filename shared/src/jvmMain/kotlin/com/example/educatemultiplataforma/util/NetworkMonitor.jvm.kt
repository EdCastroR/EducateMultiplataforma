package com.example.educatemultiplataforma.util

class JvmNetworkMonitor : NetworkMonitor {
    override fun isOnline(): Boolean {
        return try {
            val process = Runtime.getRuntime().exec("ping -c 1 8.8.8.8")
            process.waitFor() == 0
        } catch (_: Exception) {
            true
        }
    }
}
