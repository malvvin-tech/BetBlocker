package com.betblocker.betblocker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController

// --- IMPORT NAVIGASI & DATABASE ---
import com.betblocker.betblocker.navigation.AppNavGraph
// Pastikan import ini sesuai dengan lokasi file UserSession abang (bisa di .utils atau .data)
import com.betblocker.betblocker.utils.UserSession

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Inisialisasi Database
        // (Kalau UserSession merah, coba hapus baris import di atas & Alt+Enter ulang di sini)
        UserSession.initDatabase(applicationContext)

        setContent {
            // 2. Gunakan MaterialTheme Standar (Pengganti BetBlockerTheme biar gak error)
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // 3. Buat NavController (Supir) dan serahkan ke AppNavGraph
                    val navController = rememberNavController()
                    AppNavGraph(navController = navController)
                }
            }
        }
    }
}