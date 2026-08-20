package com.example.demo_nightsafe

import android.app.Application
import android.preference.PreferenceManager
import dagger.hilt.android.HiltAndroidApp
import org.osmdroid.config.Configuration
import java.io.File

@HiltAndroidApp
class NightSafeApp : Application() {
    override fun onCreate() {
        super.onCreate()
        
        // Initialize OSMDroid Configuration
        val osmConfig = Configuration.getInstance()
        
        // CRITICAL: Mimic a standard high-authority browser to bypass 403/Access Denied
        osmConfig.userAgentValue = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36"
        
        // Force OSMDroid to use private internal storage for tiles
        val basePath = File(filesDir, "osmdroid")
        if (!basePath.exists()) basePath.mkdirs()
            
        val tileCache = File(basePath, "tiles")
        if (!tileCache.exists()) tileCache.mkdirs()
        
        osmConfig.osmdroidBasePath = basePath
        osmConfig.osmdroidTileCache = tileCache
        
        // Load configuration with shared preferences
        osmConfig.load(this, PreferenceManager.getDefaultSharedPreferences(this))
    }
}
