package com.example.educatemultiplataforma

import android.content.Intent
import android.net.Uri

actual fun openInBrowser(url: String) {
    try {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        AndroidContextHolder.context.startActivity(intent)
    } catch (_: Exception) { }
}
