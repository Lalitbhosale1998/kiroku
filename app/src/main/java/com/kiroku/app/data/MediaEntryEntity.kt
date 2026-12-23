package com.kiroku.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "media_entries")
data class MediaEntryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val title: String,
    val japaneseTitle: String = "",
    val season: Int? = null,
    val category: String,
    val isDone: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)
