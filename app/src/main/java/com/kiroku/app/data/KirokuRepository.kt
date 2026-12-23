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

    suspend fun seedInitialLibraryIfNeeded() = withContext(Dispatchers.IO) {
        seedAssetBundleIfNeeded(
            assetFileName = "initial_anime.json",
            defaultCategory = MediaCategory.ANIME,
            defaultIsDone = true,
            isAlreadySeeded = preferences::isInitialAnimeSeeded,
            markSeeded = { preferences.setInitialAnimeSeeded(true) }
        )
        seedAssetBundleIfNeeded(
            assetFileName = "initial_series_games.json",
            defaultCategory = MediaCategory.GAME,
            defaultIsDone = false,
            isAlreadySeeded = preferences::isInitialSeriesGamesSeeded,
            markSeeded = { preferences.setInitialSeriesGamesSeeded(true) }
        )
    }

    private suspend fun seedAssetBundleIfNeeded(
        assetFileName: String,
        defaultCategory: String,
        defaultIsDone: Boolean,
        isAlreadySeeded: suspend () -> Boolean,
        markSeeded: suspend () -> Unit
    ) {
        if (isAlreadySeeded()) return

        val jsonText = runCatching {
            context.assets.open(assetFileName).bufferedReader().use { it.readText() }
        }.getOrNull() ?: return

        val array = JSONArray(jsonText)
        val existingKeys = dao.getAll().map { entry ->
            Triple(entry.category, entry.title.trim().lowercase(), entry.season)
        }.toHashSet()

        val baseTimestamp = System.currentTimeMillis() - 10_000L
        val toInsert = buildList {
            for (i in 0 until array.length()) {
                val obj = array.getJSONObject(i)
                val title = obj.optString("title").trim()
                if (title.isEmpty()) continue
                val category = obj.optString("category").takeIf { it in MediaCategory.all } ?: defaultCategory
                val rawSeason = if (obj.isNull("season")) null else obj.optInt("season").takeIf { it > 0 }
                val season = if (category == MediaCategory.GAME) null else rawSeason
                val key = Triple(category, title.lowercase(), season)
                if (existingKeys.add(key)) {
                    add(
                        MediaEntryEntity(
                            title = title,
                            season = season,
                            category = category,
                            isDone = defaultIsDone,
                            createdAt = baseTimestamp - i
                        )
                    )
                }
            }
        }

        if (toInsert.isNotEmpty()) {
            dao.insertAll(toInsert)
        }
        markSeeded()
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
