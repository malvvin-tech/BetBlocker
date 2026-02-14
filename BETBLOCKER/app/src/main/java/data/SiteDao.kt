package com.betblocker.betblocker.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface SiteDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun insert(site: BlockedSite)

    @Query("SELECT * FROM blocked_sites")
    fun getAllSites(): List<BlockedSite>

    // [BARU] Ambil laporan HANYA milik username tertentu
    @Query("SELECT * FROM blocked_sites WHERE username = :username")
    fun getSitesByUser(username: String): List<BlockedSite>

    @Query("SELECT EXISTS(SELECT 1 FROM blocked_sites WHERE url = :url)")
    fun isExists(url: String): Boolean
}