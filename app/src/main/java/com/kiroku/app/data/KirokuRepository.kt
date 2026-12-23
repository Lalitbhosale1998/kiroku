package com.kiroku.app.data

import kotlinx.coroutines.flow.Flow

class KirokuRepository(
    private val dao: MediaDao,
    val preferences: KirokuPreferences
) {
    fun observeCategory(category: String): Flow<List<MediaEntryEntity>> {
        return dao.observeByCategory(category)
    }

    suspend fun addEntry(
        title: String,
        japaneseTitle: String,
        season: Int?,
        category: String
    ) {
        val cleanTitle = title.trim()
        if (cleanTitle.isEmpty()) return
        val cleanSeason = if (category == MediaCategory.GAME) null else season?.takeIf { it > 0 }
        dao.insert(
            MediaEntryEntity(
                title = cleanTitle,
                japaneseTitle = japaneseTitle.trim(),
                season = cleanSeason,
                category = category
            )
        )
    }

    suspend fun toggleDone(entry: MediaEntryEntity) {
        dao.update(entry.copy(isDone = !entry.isDone))
    }

    suspend fun updateEntry(
        entry: MediaEntryEntity,
        newTitle: String,
        newJapaneseTitle: String,
        newSeason: Int?,
        newCategory: String
    ) {
        val cleanTitle = newTitle.trim()
        if (cleanTitle.isEmpty()) return
        val cleanSeason = if (newCategory == MediaCategory.GAME) null else newSeason?.takeIf { it > 0 }
        dao.update(
            entry.copy(
                title = cleanTitle,
                japaneseTitle = newJapaneseTitle.trim(),
                season = cleanSeason,
                category = newCategory
            )
        )
    }

    suspend fun deleteEntry(id: Long) {
        dao.deleteById(id)
    }
}
