package com.kiroku.app.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface MediaDao {

    @Query("SELECT * FROM media_entries ORDER BY isDone ASC, createdAt DESC")
    fun observeAll(): Flow<List<MediaEntryEntity>>

    @Query("SELECT * FROM media_entries WHERE category = :category ORDER BY isDone ASC, createdAt DESC")
    fun observeByCategory(category: String): Flow<List<MediaEntryEntity>>

    @Query("SELECT * FROM media_entries")
    suspend fun getAll(): List<MediaEntryEntity>

    @Query("SELECT * FROM media_entries WHERE category = :category")
    suspend fun getByCategory(category: String): List<MediaEntryEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entry: MediaEntryEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(entries: List<MediaEntryEntity>)

    @Update
    suspend fun update(entry: MediaEntryEntity)

    @Query("DELETE FROM media_entries WHERE id = :id")
    suspend fun deleteById(id: Long)
}
