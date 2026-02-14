package com.betblocker.betblocker.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun registerUser(user: User)

    @Query("SELECT * FROM user_table WHERE username = :username LIMIT 1")
    fun checkUsername(username: String): User?

    @Query("SELECT * FROM user_table WHERE username = :username AND password = :password LIMIT 1")
    fun loginUser(username: String, password: String): User?

    // [BARU] FUNGSI UPDATE ROLE (PENTING!)
    @Query("UPDATE user_table SET role = :newRole WHERE username = :username")
    fun updateUserRole(username: String, newRole: String)
}