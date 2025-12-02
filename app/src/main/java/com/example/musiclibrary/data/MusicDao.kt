/**
 * ------------------------------------------------------------
 * Project: Music Library App
 * File: MusicDao.kt
 * crud
 * ------------------------------------------------------------
 */
package com.example.musiclibrary.data

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface MusicDao {
    @Query("SELECT * FROM music ORDER BY title ASC")
    fun getAll(): LiveData<List<Music>>
//inserts new song
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: Music)
//updates new song
    @Update
    suspend fun update(item: Music)
//deletes
    @Delete
    suspend fun delete(item: Music)

    @Query("DELETE FROM music")
    suspend fun deleteAll()
}
