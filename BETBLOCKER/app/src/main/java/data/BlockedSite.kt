package com.betblocker.betblocker.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "blocked_sites")
data class BlockedSite(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val url: String,
    val reportedBy: String, // Ini kita pakai buat nyimpen Role (Warrior/Guardian)
    val username: String    // [BARU] Ini buat nyimpen Nama User (misal: "Cikal")
)