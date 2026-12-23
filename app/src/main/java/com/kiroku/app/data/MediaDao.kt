package com.kiroku.app.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface MediaDao {

    @Query("SELECT * FROM media_entries WHERE category = :category ORDER BY isDone ASC, createdAt DESC")
    fun observeByCategory(category: String): Flow<List<MediaEntryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entry: MediaEntryEntity): Long

    @Update
    suspend fun update(entry: MediaEntryEntity)

    @Query("DELETE FROM media_entries WHERE id = :id")
    suspend fun deleteById(id: Long)
}
