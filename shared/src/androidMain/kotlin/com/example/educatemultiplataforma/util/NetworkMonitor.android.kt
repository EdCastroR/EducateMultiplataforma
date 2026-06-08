package com.example.educatemultiplataforma.util

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import com.example.educatemultiplataforma.AndroidContextHolder

class AndroidNetworkMonitor : NetworkMonitor {
    override fun isOnline(): Boolean {
        val context = AndroidContextHolder.context
        val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager
            ?: return false
        val network = connectivityManager.activeNetwork ?: return false
        val capabilities = connectivityManager.getNetworkCapabilities(network) ?: return false
        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }
}