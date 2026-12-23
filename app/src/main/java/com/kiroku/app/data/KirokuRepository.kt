package com.kiroku.app.data

import kotlinx.coroutines.flow.Flow

class KirokuRepository(
    private val dao: MediaDao,
    val preferences: KirokuPreferences
) {
    fun observeCategory(category: String): Flow<List<MediaEntryEntity>> {
        return dao.observeByCategory(category)
    }

    suspend fun addEntry(title: String, category: String) {
        val cleanTitle = title.trim()
        if (cleanTitle.isEmpty()) return
        dao.insert(
            MediaEntryEntity(
                title = cleanTitle,
                category = category
            )
        )
    }

    suspend fun toggleDone(entry: MediaEntryEntity) {
        dao.update(entry.copy(isDone = !entry.isDone))
    }

    suspend fun updateEntry(entry: MediaEntryEntity, newTitle: String, newCategory: String) {
        val cleanTitle = newTitle.trim()
        if (cleanTitle.isEmpty()) return
        dao.update(
            entry.copy(
                title = cleanTitle,
                category = newCategory
            )
        )
    }

    suspend fun deleteEntry(id: Long) {
        dao.deleteById(id)
    }
}
