package com.kiroku.app.data

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import org.json.JSONArray

class KirokuRepository(
    private val context: Context,
    private val dao: MediaDao,
    val preferences: KirokuPreferences
) {
    fun observeAll(): Flow<List<MediaEntryEntity>> {
        return dao.observeAll()
    }

    fun observeCategory(category: String): Flow<List<MediaEntryEntity>> {
        return dao.observeByCategory(category)
    }

    suspend fun seedInitialAnimeIfNeeded() = withContext(Dispatchers.IO) {
        if (preferences.isInitialAnimeSeeded()) return@withContext

        val jsonText = runCatching {
            context.assets.open("initial_anime.json").bufferedReader().use { it.readText() }
        }.getOrNull() ?: return@withContext

        val array = JSONArray(jsonText)
        val existing = dao.getByCategory(MediaCategory.ANIME)
        val existingKeys = existing.map { entry ->
            entry.title.trim().lowercase() to entry.season
        }.toHashSet()

        val baseTimestamp = System.currentTimeMillis() - 10_000L
        val toInsert = buildList {
            for (i in 0 until array.length()) {
                val obj = array.getJSONObject(i)
                val title = obj.optString("title").trim()
                if (title.isEmpty()) continue
                val season = if (obj.isNull("season")) null else obj.optInt("season").takeIf { it > 0 }
                val key = title.lowercase() to season
                if (existingKeys.add(key)) {
                    add(
                        MediaEntryEntity(
                            title = title,
                            season = season,
                            category = MediaCategory.ANIME,
                            isDone = true,
                            createdAt = baseTimestamp - i
                        )
                    )
                }
            }
        }

        if (toInsert.isNotEmpty()) {
            dao.insertAll(toInsert)
        }
        preferences.setInitialAnimeSeeded(true)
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
