/**
 * ------------------------------------------------------------
 * Project: Music Library App
 * File: Music.kt
 * Holds the input info
 * ------------------------------------------------------------
 */
package com.example.musiclibrary.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "music")
data class Music(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val artist: String,
    val album: String,
    val year: Int?,
    val rating: Float?
)
