package com.betblocker.betblocker.utils

import android.content.Context
import com.betblocker.betblocker.data.AppDatabase
import com.betblocker.betblocker.data.BlockedSite
import com.betblocker.betblocker.data.User

object UserSession {
    var nickname: String = ""
    var currentRole: String = "" // Role di RAM
    var warriorStreak: Int = 1
    var guardianExp: Int = 0

    // Koneksi Database
    private var database: AppDatabase? = null

    // List Hybrid (RAM + Database)
    val blockedSites = mutableListOf(
        "judi", "slot", "bet", "gacor", "zeus", "pragmatic",
        "rtp", "poker", "togel", "hk", "sgp", "mahjong"
    )

    fun initDatabase(context: Context) {
        database = AppDatabase.getDatabase(context)

        // Ambil data blokir global
        val allSites = database?.siteDao()?.getAllSites()
        allSites?.forEach { site ->
            if (!blockedSites.contains(site.url)) {
                blockedSites.add(site.url)
            }
        }
    }

    // [BARU] Simpan Role Permanen ke Database (Panggil saat Assessment selesai)
    fun saveRoleToDb(newRole: String) {
        currentRole = newRole // Update di RAM
        if (nickname.isNotEmpty()) {
            database?.userDao()?.updateUserRole(nickname, newRole) // Update di Database
        }
    }

    fun addBlockedSite(url: String) {
        val cleanUrl = url.trim().lowercase().replace(" ", "")
        if (!blockedSites.contains(cleanUrl)) {
            blockedSites.add(cleanUrl)
        }
        val isExists = database?.siteDao()?.isExists(cleanUrl) ?: false
        if (!isExists) {
            val safeNickname = if (nickname.isEmpty()) "Anonim" else nickname
            val newSite = BlockedSite(
                url = cleanUrl,
                reportedBy = currentRole,
                username = safeNickname
            )
            database?.siteDao()?.insert(newSite)
        }
    }

    fun getReportHistory(): List<BlockedSite> {
        val safeNickname = if (nickname.isEmpty()) "Anonim" else nickname
        return database?.siteDao()?.getSitesByUser(safeNickname)?.reversed() ?: emptyList()
    }

    fun registerNewUser(user: User): String {
        val existingUser = database?.userDao()?.checkUsername(user.username)
        return if (existingUser == null) {
            database?.userDao()?.registerUser(user)
            "Sukses"
        } else {
            "Username sudah dipakai!"
        }
    }

    fun loginFromDb(u: String, p: String): User? {
        return database?.userDao()?.loginUser(u, p)
    }

    fun addStreak() { warriorStreak++ }
}