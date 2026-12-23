package com.kiroku.app.ui.home

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.kiroku.app.data.AppFontStyle
import com.kiroku.app.data.AppThemeMode
import com.kiroku.app.data.KirokuDatabase
import com.kiroku.app.data.KirokuPreferences
import com.kiroku.app.data.KirokuRepository
import com.kiroku.app.data.MediaCategory
import com.kiroku.app.data.MediaEntryEntity
import com.kiroku.app.data.StatusFilter
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class KirokuViewModel(application: Application) : AndroidViewModel(application) {

    private val preferences = KirokuPreferences(application)
    private val repository = KirokuRepository(
        dao = KirokuDatabase.getInstance(application).mediaDao(),
        preferences = preferences
    )

    private val _uiState = MutableStateFlow(KirokuUiState())
    val uiState: StateFlow<KirokuUiState> = _uiState.asStateFlow()

    init {
        observePreferences()
        observeEntries()
    }

    private fun observePreferences() {
        viewModelScope.launch {
            preferences.prefsFlow.collect { prefs ->
                _uiState.update { state ->
                    val direction = if (state.selectedCategory == prefs.selectedCategory) {
                        state.categoryNavDirection
                    } else if (MediaCategory.ordinal(prefs.selectedCategory) >= MediaCategory.ordinal(state.selectedCategory)) {
                        1
                    } else {
                        -1
                    }
                    state.copy(
                        selectedCategory = prefs.selectedCategory,
                        categoryNavDirection = direction,
                        statusFilter = prefs.statusFilter,
                        themeMode = prefs.themeMode,
                        fontStyle = prefs.fontStyle,
                        isGridLayout = prefs.isGridLayout
                    )
                }
            }
        }
    }

    private fun observeEntries() {
        viewModelScope.launch {
            preferences.prefsFlow
                .map { it.selectedCategory }
                .distinctUntilChanged()
                .flatMapLatest { category ->
                    repository.observeCategory(category).map { items -> category to items }
                }
                .collect { (category, items) ->
                    _uiState.update { state ->
                        val sameCategory = state.loadedCategory == category
                        val prevComplete = sameCategory && state.totalCount > 0 && state.doneCount == state.totalCount
                        val nextComplete = items.isNotEmpty() && items.all { it.isDone }
                        val celebrateIncrement = if (sameCategory && !prevComplete && nextComplete) 1 else 0
                        state.copy(
                            loadedCategory = category,
                            entries = items,
                            tabCelebrationCount = state.tabCelebrationCount + celebrateIncrement
                        )
                    }
                }
        }
    }

    fun selectCategory(category: String) {
        if (_uiState.value.selectedCategory == category) return
        val direction = if (MediaCategory.ordinal(category) >= MediaCategory.ordinal(_uiState.value.selectedCategory)) 1 else -1
        _uiState.update { it.copy(categoryNavDirection = direction, statusNotice = null) }
        viewModelScope.launch {
            preferences.setSelectedCategory(category)
        }
    }

    fun toggleDone(entry: MediaEntryEntity) {
        viewModelScope.launch {
            repository.toggleDone(entry)
        }
    }

    fun openAddSheet() {
        _uiState.update { it.copy(addSheetOpen = true, editingEntry = null) }
    }

    fun dismissEditorSheet() {
        _uiState.update { it.copy(addSheetOpen = false, editingEntry = null) }
    }

    fun openEditSheet(entry: MediaEntryEntity) {
        _uiState.update { it.copy(editingEntry = entry, addSheetOpen = false) }
    }

    fun addEntry(
        title: String,
        japaneseTitle: String,
        season: Int?,
        category: String
    ) {
        val clean = title.trim()
        if (clean.isEmpty()) return
        _uiState.update { it.copy(addSheetOpen = false, statusNotice = null) }
        viewModelScope.launch {
            repository.addEntry(clean, japaneseTitle, season, category)
            if (category != _uiState.value.selectedCategory) {
                preferences.setSelectedCategory(category)
            }
        }
    }

    fun saveEdit(
        entry: MediaEntryEntity,
        newTitle: String,
        newJapaneseTitle: String,
        newSeason: Int?,
        newCategory: String
    ) {
        val clean = newTitle.trim()
        if (clean.isEmpty()) return
        _uiState.update { it.copy(editingEntry = null, statusNotice = "Updated") }
        viewModelScope.launch {
            repository.updateEntry(entry, clean, newJapaneseTitle, newSeason, newCategory)
        }
    }

    fun deleteEntry(entry: MediaEntryEntity) {
        _uiState.update { it.copy(editingEntry = null, statusNotice = "Removed") }
        viewModelScope.launch {
            repository.deleteEntry(entry.id)
        }
    }

    fun toggleSearch() {
        _uiState.update {
            val opening = !it.searchOpen
            it.copy(
                searchOpen = opening,
                searchQuery = if (opening) it.searchQuery else ""
            )
        }
    }

    fun closeSearch() {
        _uiState.update { it.copy(searchOpen = false, searchQuery = "") }
    }

    fun onSearchQueryChange(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun cycleFilter() {
        val next = when (_uiState.value.statusFilter) {
            StatusFilter.ALL -> StatusFilter.ACTIVE
            StatusFilter.ACTIVE -> StatusFilter.DONE
            StatusFilter.DONE -> StatusFilter.ALL
        }
        val notice = when (next) {
            StatusFilter.ALL -> "Filter: All"
            StatusFilter.ACTIVE -> if (_uiState.value.selectedCategory == MediaCategory.GAME) "Filter: To Play" else "Filter: To Watch"
            StatusFilter.DONE -> "Filter: Done"
        }
        _uiState.update { it.copy(statusFilter = next, statusNotice = notice) }
        viewModelScope.launch {
            preferences.setStatusFilter(next)
        }
    }

    fun cycleTheme() {
        val next = when (_uiState.value.themeMode) {
            AppThemeMode.AUTO -> AppThemeMode.LIGHT
            AppThemeMode.LIGHT -> AppThemeMode.DARK
            AppThemeMode.DARK -> AppThemeMode.AUTO
        }
        val notice = when (next) {
            AppThemeMode.AUTO -> "Theme: Auto"
            AppThemeMode.LIGHT -> "Theme: Light"
            AppThemeMode.DARK -> "Theme: Dark"
        }
        _uiState.update { it.copy(themeMode = next, statusNotice = notice) }
        viewModelScope.launch {
            preferences.setThemeMode(next)
        }
    }

    fun toggleLayoutMode() {
        val nextGrid = !_uiState.value.isGridLayout
        val notice = if (nextGrid) "Grid" else "List"
        _uiState.update { it.copy(isGridLayout = nextGrid, statusNotice = notice) }
        viewModelScope.launch {
            preferences.setGridLayout(nextGrid)
        }
    }

    fun cycleFontStyle() {
        val next = when (_uiState.value.fontStyle) {
            AppFontStyle.AUTO -> AppFontStyle.KIWI
            AppFontStyle.KIWI -> AppFontStyle.WDXL
            AppFontStyle.WDXL -> AppFontStyle.AUTO
        }
        _uiState.update { it.copy(fontStyle = next, statusNotice = next.label) }
        viewModelScope.launch {
            preferences.setFontStyle(next)
        }
    }

    fun clearStatusNotice() {
        _uiState.update { it.copy(statusNotice = null) }
    }
}
