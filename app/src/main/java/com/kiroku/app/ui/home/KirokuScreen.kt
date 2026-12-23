package com.kiroku.app.ui.home

import androidx.activity.compose.PredictiveBackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items as staggeredItems
import androidx.compose.foundation.lazy.staggeredgrid.rememberLazyStaggeredGridState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.BrightnessAuto
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.FilterList
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material.icons.rounded.Tv
import androidx.compose.material.icons.rounded.ViewAgenda
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonGroup
import androidx.compose.material3.ButtonGroupDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.FloatingToolbarDefaults
import androidx.compose.material3.HorizontalFloatingToolbar
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LinearWavyProgressIndicator
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ToggleButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextMotion
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.Velocity
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.util.lerp
import androidx.compose.runtime.rememberCoroutineScope
import kotlin.math.abs
import kotlin.math.roundToInt
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kiroku.app.data.AppFontStyle
import com.kiroku.app.data.AppThemeMode
import com.kiroku.app.data.MediaCategory
import com.kiroku.app.data.MediaEntryEntity
import com.kiroku.app.data.StatusFilter
import com.kiroku.app.ui.components.DoneShapeBurst
import com.kiroku.app.ui.components.ExpressiveBackdrop
import com.kiroku.app.ui.components.TabCompletionBurst
import com.kiroku.app.ui.components.rememberPixelHaptics
import com.kiroku.app.ui.theme.JapaneseLocale
import com.kiroku.app.ui.theme.KiwiMaruFontFamily
import com.kiroku.app.ui.theme.WdxlLubrifontFamily
import com.kiroku.app.ui.theme.japaneseFontFor
import com.kiroku.app.ui.theme.rememberAnimatedOutfitFontFamily
import com.kiroku.app.ui.theme.rememberEntryTitleTextStyle
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private data class CategoryPageSnapshot(
    val category: String,
    val isGridLayout: Boolean,
    val totalInCategory: Int,
    val visibleEntries: List<MediaEntryEntity>,
    val statusFilter: StatusFilter,
    val searchQuery: String
)

@Composable
fun KirokuRoute(
    viewModel: KirokuViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val haptics = rememberPixelHaptics()

    LaunchedEffect(uiState.statusNotice) {
        if (uiState.statusNotice != null) {
            delay(2200L)
            viewModel.clearStatusNotice()
        }
    }

    var lastCelebrated by remember { mutableIntStateOf(uiState.tabCelebrationCount) }
    LaunchedEffect(uiState.tabCelebrationCount) {
        if (uiState.tabCelebrationCount > lastCelebrated) {
            lastCelebrated = uiState.tabCelebrationCount
            haptics.tabComplete()
        }
    }

    val searchBackProgress = remember { Animatable(0f) }
    val backCancelSpec = MaterialTheme.motionScheme.fastSpatialSpec<Float>()

    LaunchedEffect(uiState.searchOpen) {
        if (uiState.searchOpen) {
            searchBackProgress.snapTo(0f)
        }
    }

    PredictiveBackHandler(enabled = uiState.searchOpen) { backEvents ->
        try {
            backEvents.collect { event ->
                searchBackProgress.snapTo(event.progress.coerceIn(0f, 1f))
            }
            viewModel.closeSearch()
        } catch (_: CancellationException) {
            searchBackProgress.animateTo(0f, animationSpec = backCancelSpec)
        }
    }

    KirokuScreen(
        uiState = uiState,
        searchBackProgress = searchBackProgress.value,
        onSelectCategory = { category ->
            haptics.tap()
            viewModel.selectCategory(category)
        },
        onToggleDone = { entry ->
            if (entry.isDone) haptics.unmark() else haptics.donePop()
            viewModel.toggleDone(entry)
        },
        onOpenAdd = {
            haptics.tap()
            viewModel.openAddSheet()
        },
        onOpenEdit = { entry ->
            haptics.tap()
            viewModel.openEditSheet(entry)
        },
        onDismissEditor = {
            viewModel.dismissEditorSheet()
        },
        onSaveNew = { title, japaneseTitle, season, category ->
            haptics.donePop()
            viewModel.addEntry(title, japaneseTitle, season, category)
        },
        onSaveEdit = { entry, title, japaneseTitle, season, category ->
            haptics.donePop()
            viewModel.saveEdit(entry, title, japaneseTitle, season, category)
        },
        onDeleteEntry = { entry ->
            haptics.remove()
            viewModel.deleteEntry(entry)
        },
        onToggleSearch = {
            haptics.tap()
            viewModel.toggleSearch()
        },
        onSearchQueryChange = viewModel::onSearchQueryChange,
        onToggleLayout = {
            haptics.tap()
            viewModel.toggleLayoutMode()
        },
        onCycleFilter = {
            haptics.tap()
            viewModel.cycleFilter()
        },
        onCycleFont = {
            haptics.tap()
            viewModel.cycleFontStyle()
        },
        onCycleTheme = {
            haptics.tap()
            viewModel.cycleTheme()
        },
        onOpenOverview = {
            haptics.tap()
            viewModel.openOverviewSheet()
        },
        onDismissOverview = {
            viewModel.dismissOverviewSheet()
        },
        onJumpToEntry = { entry ->
            haptics.tap()
            viewModel.jumpToEntry(entry)
        },
        onConsumeJump = viewModel::consumeJumpEvent
    )
}

@Composable
private fun KirokuScreen(
    uiState: KirokuUiState,
    searchBackProgress: Float,
    onSelectCategory: (String) -> Unit,
    onToggleDone: (MediaEntryEntity) -> Unit,
    onOpenAdd: () -> Unit,
    onOpenEdit: (MediaEntryEntity) -> Unit,
    onDismissEditor: () -> Unit,
    onSaveNew: (String, String, Int?, String) -> Unit,
    onSaveEdit: (MediaEntryEntity, String, String, Int?, String) -> Unit,
    onDeleteEntry: (MediaEntryEntity) -> Unit,
    onToggleSearch: () -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onToggleLayout: () -> Unit,
    onCycleFilter: () -> Unit,
    onCycleFont: () -> Unit,
    onCycleTheme: () -> Unit,
    onOpenOverview: () -> Unit,
    onDismissOverview: () -> Unit,
    onJumpToEntry: (MediaEntryEntity) -> Unit,
    onConsumeJump: (Int) -> Unit
) {
    val safeInsets = WindowInsets.safeDrawing.asPaddingValues()
    val motionScheme = MaterialTheme.motionScheme
    val searchFocusRequester = remember { FocusRequester() }
    var highlightedEntryId by remember { mutableStateOf<Long?>(null) }
    var dockExpanded by remember { mutableStateOf(true) }
    var headerCompact by remember { mutableStateOf(false) }

    val anySheetOpen = uiState.addSheetOpen || uiState.editingEntry != null || uiState.overviewSheetOpen
    val sheetDepthScale by animateFloatAsState(
        targetValue = if (anySheetOpen) 0.94f else 1f,
        animationSpec = motionScheme.defaultSpatialSpec(),
        label = "sheet_depth_scale"
    )
    val sheetDepthCorner by animateDpAsState(
        targetValue = if (anySheetOpen) 28.dp else 0.dp,
        animationSpec = motionScheme.defaultSpatialSpec(),
        label = "sheet_depth_corner"
    )
    val sheetDepthAlpha by animateFloatAsState(
        targetValue = if (anySheetOpen) 0.85f else 1f,
        animationSpec = motionScheme.defaultEffectsSpec(),
        label = "sheet_depth_alpha"
    )

    LaunchedEffect(uiState.selectedCategory, uiState.isGridLayout) {
        dockExpanded = true
        headerCompact = false
    }

    LaunchedEffect(uiState.searchOpen, uiState.visibleEntries.isEmpty()) {
        if (uiState.searchOpen || uiState.visibleEntries.isEmpty()) {
            dockExpanded = true
            headerCompact = false
        }
    }

    LaunchedEffect(uiState.searchOpen) {
        if (uiState.searchOpen) {
            delay(90L)
            searchFocusRequester.requestFocus()
        }
    }

    LaunchedEffect(highlightedEntryId) {
        if (highlightedEntryId != null) {
            delay(1500L)
            highlightedEntryId = null
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        ExpressiveBackdrop()

        Box(
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    scaleX = sheetDepthScale
                    scaleY = sheetDepthScale
                    alpha = sheetDepthAlpha
                    if (sheetDepthCorner > 0.dp) {
                        shape = RoundedCornerShape(sheetDepthCorner)
                        clip = true
                    }
                }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = safeInsets.calculateTopPadding()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                TopWavyHeader(
                    progress = uiState.progressFraction,
                    doneCount = uiState.doneCount,
                    totalCount = uiState.totalCount,
                    celebrationCount = uiState.tabCelebrationCount,
                    selectedCategory = uiState.selectedCategory,
                    statusNotice = uiState.statusNotice,
                    isCompact = headerCompact,
                    onSelectCategory = onSelectCategory,
                    onExpandHeader = { headerCompact = false },
                    onOpenOverview = onOpenOverview,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )

                AnimatedVisibility(
                    visible = uiState.searchOpen,
                    enter = fadeIn(motionScheme.defaultEffectsSpec()) +
                        slideInVertically(motionScheme.defaultSpatialSpec()) { -it / 3 },
                    exit = fadeOut(motionScheme.fastEffectsSpec()) +
                        slideOutVertically(motionScheme.fastSpatialSpec()) { -it / 3 }
                ) {
                    OutlinedTextField(
                        value = uiState.searchQuery,
                        onValueChange = onSearchQueryChange,
                        singleLine = true,
                        shape = CircleShape,
                        leadingIcon = {
                            Icon(imageVector = Icons.Rounded.Search, contentDescription = null)
                        },
                        trailingIcon = {
                            IconButton(
                                onClick = {
                                    if (uiState.searchQuery.isNotEmpty()) {
                                        onSearchQueryChange("")
                                    } else {
                                        onToggleSearch()
                                    }
                                }
                            ) {
                                Icon(imageVector = Icons.Rounded.Close, contentDescription = "Close search")
                            }
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                            focusedBorderColor = MaterialTheme.colorScheme.tertiary,
                            unfocusedBorderColor = Color.Transparent
                        ),
                        textStyle = rememberEntryTitleTextStyle(
                            title = uiState.searchQuery,
                            fontStyle = uiState.fontStyle,
                            targetWeight = 520,
                            label = "search_title_wght"
                        ),
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp)
                            .padding(top = 12.dp)
                            .graphicsLayer {
                                val p = searchBackProgress.coerceIn(0f, 1f)
                                val scale = lerp(1f, 0.88f, p)
                                scaleX = scale
                                scaleY = scale
                                translationY = -p * 18.dp.toPx()
                                alpha = lerp(1f, 0.35f, p)
                            }
                            .focusRequester(searchFocusRequester)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                val slideSpec = motionScheme.defaultSpatialSpec<IntOffset>()
                val fadeInSpec = motionScheme.defaultEffectsSpec<Float>()
                val fadeOutSpec = motionScheme.fastEffectsSpec<Float>()
                val scaleSpec = motionScheme.defaultSpatialSpec<Float>()

                AnimatedContent(
                    targetState = CategoryPageSnapshot(
                        category = uiState.selectedCategory,
                        isGridLayout = uiState.isGridLayout,
                        totalInCategory = uiState.totalCount,
                        visibleEntries = uiState.visibleEntries,
                        statusFilter = uiState.statusFilter,
                        searchQuery = uiState.searchQuery
                    ),
                    contentKey = { it.category to it.isGridLayout },
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    transitionSpec = {
                        val categoryChanged = targetState.category != initialState.category
                        if (categoryChanged) {
                            val forward = uiState.categoryNavDirection >= 0
                            val enterSlide = slideInHorizontally(slideSpec) { w ->
                                if (forward) w / 4 else -w / 4
                            }
                            val exitSlide = slideOutHorizontally(slideSpec) { w ->
                                if (forward) -w / 4 else w / 4
                            }
                            (enterSlide +
                                fadeIn(fadeInSpec) +
                                scaleIn(initialScale = 0.94f, animationSpec = scaleSpec))
                                .togetherWith(
                                    exitSlide +
                                        fadeOut(fadeOutSpec) +
                                        scaleOut(targetScale = 0.94f, animationSpec = scaleSpec)
                                )
                                .using(SizeTransform(clip = false))
                        } else {
                            (fadeIn(fadeInSpec) +
                                scaleIn(initialScale = 0.92f, animationSpec = scaleSpec))
                                .togetherWith(
                                    fadeOut(fadeOutSpec) +
                                        scaleOut(targetScale = 0.95f, animationSpec = scaleSpec)
                                )
                                .using(SizeTransform(clip = false))
                        }
                    },
                    label = "category_page_switch"
                ) { page ->
                    if (page.visibleEntries.isEmpty()) {
                        EmptyCategoryState(
                            category = page.category,
                            fontStyle = uiState.fontStyle,
                            hasAnyInCategory = page.totalInCategory > 0,
                            statusFilter = page.statusFilter,
                            searchQuery = page.searchQuery,
                            onAddClick = onOpenAdd,
                            bottomClearance = safeInsets.calculateBottomPadding() + 96.dp,
                            modifier = Modifier.padding(horizontal = 20.dp)
                        )
                    } else {
                        ScrollableCategoryPage(
                            page = page,
                            fontStyle = uiState.fontStyle,
                            searchOpen = uiState.searchOpen,
                            highlightedEntryId = highlightedEntryId,
                            jumpEvent = uiState.jumpEvent,
                            bottomContentPadding = safeInsets.calculateBottomPadding() + 104.dp,
                            onHighlightEntry = { highlightedEntryId = it },
                            onConsumeJump = onConsumeJump,
                            onDockExpandedChange = { expanded -> dockExpanded = expanded },
                            onHeaderCompactChange = { compact -> headerCompact = compact },
                            onToggleDone = onToggleDone,
                            onOpenEdit = onOpenEdit
                        )
                    }
                }
            }

            ThumbZoneFloatingDock(
                expanded = dockExpanded || uiState.searchOpen,
                isGridLayout = uiState.isGridLayout,
                statusFilter = uiState.statusFilter,
                fontStyle = uiState.fontStyle,
                themeMode = uiState.themeMode,
                searchOpen = uiState.searchOpen,
                onToggleSearch = onToggleSearch,
                onToggleLayout = onToggleLayout,
                onCycleFilter = onCycleFilter,
                onCycleFont = onCycleFont,
                onCycleTheme = onCycleTheme,
                onOpenAdd = onOpenAdd,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(
                        bottom = safeInsets.calculateBottomPadding() + 16.dp,
                        start = 20.dp,
                        end = 20.dp
                    )
            )
        }

        val editing = uiState.editingEntry
        if (uiState.addSheetOpen || editing != null) {
            EntryEditorBottomSheet(
                editingEntry = editing,
                allEntries = uiState.allEntries,
                defaultCategory = uiState.selectedCategory,
                fontStyle = uiState.fontStyle,
                onDismiss = onDismissEditor,
                onAdd = onSaveNew,
                onSaveEdit = onSaveEdit,
                onDelete = onDeleteEntry
            )
        } else if (uiState.overviewSheetOpen) {
            OverviewJumpBottomSheet(
                uiState = uiState,
                onSelectCategory = onSelectCategory,
                onJumpToEntry = onJumpToEntry,
                onDismiss = onDismissOverview
            )
        }
    }
}

@Composable
private fun ScrollableCategoryPage(
    page: CategoryPageSnapshot,
    fontStyle: AppFontStyle,
    searchOpen: Boolean,
    highlightedEntryId: Long?,
    jumpEvent: Pair<Int, Long>?,
    bottomContentPadding: androidx.compose.ui.unit.Dp,
    onHighlightEntry: (Long) -> Unit,
    onConsumeJump: (Int) -> Unit,
    onDockExpandedChange: (Boolean) -> Unit,
    onHeaderCompactChange: (Boolean) -> Unit,
    onToggleDone: (MediaEntryEntity) -> Unit,
    onOpenEdit: (MediaEntryEntity) -> Unit
) {
    val motionScheme = MaterialTheme.motionScheme
    val haptics = rememberPixelHaptics()
    val density = LocalDensity.current
    val scope = rememberCoroutineScope()
    val bottomDockZonePx = remember(density) { with(density) { 92.dp.toPx() } }

    val gridState = rememberLazyStaggeredGridState()
    val listState = rememberLazyListState()

    val firstVisibleIndex = if (page.isGridLayout) {
        gridState.firstVisibleItemIndex
    } else {
        listState.firstVisibleItemIndex
    }
    val canScrollForward = if (page.isGridLayout) {
        gridState.canScrollForward
    } else {
        listState.canScrollForward
    }
    val canScrollBackward = if (page.isGridLayout) {
        gridState.canScrollBackward
    } else {
        listState.canScrollBackward
    }
    val isScrollInProgress = if (page.isGridLayout) {
        gridState.isScrollInProgress
    } else {
        listState.isScrollInProgress
    }

    HandleJumpScroll(
        jumpEvent = jumpEvent,
        visibleEntries = page.visibleEntries,
        onHighlightEntry = onHighlightEntry,
        onConsumeJump = onConsumeJump,
        scrollToIndex = { idx ->
            if (page.isGridLayout) {
                gridState.animateScrollToItem(idx)
            } else {
                listState.animateScrollToItem(idx)
            }
        }
    )

    val overscrollPullPx = remember(page.category, page.isGridLayout) { Animatable(0f) }
    val scrollReturnSpec = motionScheme.defaultSpatialSpec<Float>()

    LaunchedEffect(firstVisibleIndex, canScrollBackward) {
        if (firstVisibleIndex == 0 && !canScrollBackward) {
            onDockExpandedChange(true)
            onHeaderCompactChange(false)
        }
    }

    val liveFirstVisible by rememberUpdatedState(firstVisibleIndex)
    val liveCanScrollBackward by rememberUpdatedState(canScrollBackward)
    val liveCanScrollAny by rememberUpdatedState(canScrollForward || canScrollBackward)
    val liveSearchOpen by rememberUpdatedState(searchOpen)

    val scrollConnection = remember(page.category, page.isGridLayout) {
        var downAccum = 0f
        var upAccum = 0f
        var crestHapticFired = false

        object : NestedScrollConnection {
            override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
                if (source == NestedScrollSource.UserInput) {
                    val pull = overscrollPullPx.value
                    if ((pull > 0f && available.y < 0f) || (pull < 0f && available.y > 0f)) {
                        val drained = if (pull > 0f) {
                            (pull + available.y * 0.6f).coerceAtLeast(0f)
                        } else {
                            (pull + available.y * 0.6f).coerceAtMost(0f)
                        }
                        scope.launch { overscrollPullPx.snapTo(drained) }
                    }

                    if (liveCanScrollAny) {
                        if (available.y < -1.5f) {
                            downAccum += -available.y
                            upAccum = 0f
                            if (downAccum > 32f && liveCanScrollBackward) {
                                onDockExpandedChange(false)
                            }
                            if (downAccum > 48f && !liveSearchOpen && liveFirstVisible >= 3) {
                                onHeaderCompactChange(true)
                            }
                        } else if (available.y > 1.5f) {
                            upAccum += available.y
                            downAccum = 0f
                            if (upAccum > 20f) {
                                onDockExpandedChange(true)
                            }
                            if (upAccum > 44f || liveFirstVisible <= 1) {
                                onHeaderCompactChange(false)
                            }
                        }
                    }
                }
                return Offset.Zero
            }

            override fun onPostScroll(
                consumed: Offset,
                available: Offset,
                source: NestedScrollSource
            ): Offset {
                if (source == NestedScrollSource.UserInput && abs(available.y) > 0.5f) {
                    val nextPull = (overscrollPullPx.value + available.y * 0.42f)
                        .coerceIn(-160f, 160f)
                    if (!crestHapticFired && abs(nextPull) >= 92f) {
                        crestHapticFired = true
                        haptics.tap()
                    }
                    scope.launch { overscrollPullPx.snapTo(nextPull) }
                }
                return Offset.Zero
            }

            override suspend fun onPreFling(available: Velocity): Velocity {
                crestHapticFired = false
                if (overscrollPullPx.value != 0f) {
                    scope.launch { overscrollPullPx.animateTo(0f, scrollReturnSpec) }
                }
                return Velocity.Zero
            }

            override suspend fun onPostFling(consumed: Velocity, available: Velocity): Velocity {
                crestHapticFired = false
                if (overscrollPullPx.value != 0f) {
                    scope.launch { overscrollPullPx.animateTo(0f, scrollReturnSpec) }
                }
                return Velocity.Zero
            }
        }
    }

    val isOverscrollActive by remember(page.category, page.isGridLayout) {
        derivedStateOf { abs(overscrollPullPx.value) > 4f }
    }
    val isTopOverscroll by remember(page.category, page.isGridLayout) {
        derivedStateOf { overscrollPullPx.value >= 0f }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .nestedScroll(scrollConnection)
    ) {
        if (page.isGridLayout) {
            LazyVerticalStaggeredGrid(
                state = gridState,
                columns = StaggeredGridCells.Fixed(2),
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    start = 20.dp,
                    end = 20.dp,
                    top = 6.dp,
                    bottom = bottomContentPadding
                ),
                verticalItemSpacing = 12.dp,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                staggeredItems(
                    items = page.visibleEntries,
                    key = { it.id }
                ) { entry ->
                    MediaEntryCard(
                        entry = entry,
                        fontStyle = fontStyle,
                        isGrid = true,
                        isHighlighted = entry.id == highlightedEntryId,
                        edgeScaleProvider = {
                            val info = gridState.layoutInfo
                            val item = info.visibleItemsInfo.firstOrNull { it.key == entry.id }
                            if (item == null) {
                                1f
                            } else {
                                calculateViewportEdgeScale(
                                    itemTop = item.offset.y.toFloat(),
                                    itemHeight = item.size.height.toFloat(),
                                    viewportStart = info.viewportStartOffset.toFloat(),
                                    viewportEnd = info.viewportEndOffset.toFloat(),
                                    bottomDockZonePx = bottomDockZonePx
                                )
                            }
                        },
                        onToggleDone = { onToggleDone(entry) },
                        onLongPress = { onOpenEdit(entry) },
                        modifier = Modifier.animateItem()
                    )
                }
            }
        } else {
            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    start = 20.dp,
                    end = 20.dp,
                    top = 6.dp,
                    bottom = bottomContentPadding
                ),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(
                    items = page.visibleEntries,
                    key = { it.id }
                ) { entry ->
                    MediaEntryCard(
                        entry = entry,
                        fontStyle = fontStyle,
                        isGrid = false,
                        isHighlighted = entry.id == highlightedEntryId,
                        edgeScaleProvider = {
                            val info = listState.layoutInfo
                            val item = info.visibleItemsInfo.firstOrNull { it.key == entry.id }
                            if (item == null) {
                                1f
                            } else {
                                calculateViewportEdgeScale(
                                    itemTop = item.offset.toFloat(),
                                    itemHeight = item.size.toFloat(),
                                    viewportStart = info.viewportStartOffset.toFloat(),
                                    viewportEnd = info.viewportEndOffset.toFloat(),
                                    bottomDockZonePx = bottomDockZonePx
                                )
                            }
                        },
                        onToggleDone = { onToggleDone(entry) },
                        onLongPress = { onOpenEdit(entry) },
                        modifier = Modifier.animateItem()
                    )
                }
            }
        }

        if (isOverscrollActive) {
            OverscrollCrestBadge(
                category = page.category,
                pullPxProvider = { overscrollPullPx.value },
                fontStyle = fontStyle,
                modifier = Modifier
                    .align(if (isTopOverscroll) Alignment.TopCenter else Alignment.BottomCenter)
                    .padding(
                        top = if (isTopOverscroll) 10.dp else 0.dp,
                        bottom = if (!isTopOverscroll) bottomContentPadding else 0.dp
                    )
            )
        }

        if (page.visibleEntries.size >= 6 && (canScrollForward || canScrollBackward)) {
            FloatingAlphabetScrubber(
                entries = page.visibleEntries,
                firstVisibleIndex = firstVisibleIndex,
                isScrollInProgress = isScrollInProgress,
                onScrubToIndex = { idx ->
                    if (page.isGridLayout) {
                        gridState.scrollToItem(idx)
                    } else {
                        listState.scrollToItem(idx)
                    }
                },
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .fillMaxHeight()
                    .padding(top = 12.dp, bottom = bottomContentPadding, end = 4.dp)
            )
        }
    }
}

private fun calculateViewportEdgeScale(
    itemTop: Float,
    itemHeight: Float,
    viewportStart: Float,
    viewportEnd: Float,
    bottomDockZonePx: Float
): Float {
    val safeHeight = itemHeight.coerceAtLeast(1f)
    if (itemTop < viewportStart) {
        val clipFraction = ((viewportStart - itemTop) / safeHeight).coerceIn(0f, 1f)
        return lerp(1f, 0.92f, clipFraction)
    }
    val itemBottom = itemTop + safeHeight
    val dockStart = viewportEnd - bottomDockZonePx
    if (itemBottom > dockStart) {
        val dockFraction = ((itemBottom - dockStart) / (safeHeight + bottomDockZonePx * 0.35f))
            .coerceIn(0f, 1f)
        return lerp(1f, 0.94f, dockFraction)
    }
    return 1f
}

@Composable
private fun OverscrollCrestBadge(
    category: String,
    pullPxProvider: () -> Float,
    fontStyle: AppFontStyle,
    modifier: Modifier = Modifier
) {
    val badgeFont = if (fontStyle == AppFontStyle.KIWI) {
        KiwiMaruFontFamily
    } else {
        WdxlLubrifontFamily
    }

    Surface(
        shape = categoryWatermarkShape(category),
        color = MaterialTheme.colorScheme.tertiaryContainer,
        contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
        shadowElevation = 4.dp,
        modifier = modifier
            .size(52.dp)
            .graphicsLayer {
                val pullPx = pullPxProvider()
                val fraction = (abs(pullPx) / 140f).coerceIn(0f, 1f)
                val badgeScale = lerp(0.42f, 1.06f, fraction)
                scaleX = badgeScale
                scaleY = badgeScale
                alpha = fraction.coerceIn(0f, 0.94f)
                rotationZ = pullPx * 0.65f
                translationY = pullPx * 0.16f
            }
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = "記",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontFamily = badgeFont
                )
            )
        }
    }
}

@Composable
private fun FloatingAlphabetScrubber(
    entries: List<MediaEntryEntity>,
    firstVisibleIndex: Int,
    isScrollInProgress: Boolean,
    onScrubToIndex: suspend (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val motionScheme = MaterialTheme.motionScheme
    val haptics = rememberPixelHaptics()
    val density = LocalDensity.current

    var trackHeightPx by remember { mutableIntStateOf(0) }
    var isScrubbing by remember { mutableStateOf(false) }
    var scrubFraction by remember { mutableFloatStateOf(0f) }

    var showBubble by remember { mutableStateOf(false) }
    LaunchedEffect(isScrollInProgress, isScrubbing) {
        if (isScrubbing || isScrollInProgress) {
            showBubble = true
        } else {
            delay(850L)
            showBubble = false
        }
    }

    val maxIndex = (entries.size - 1).coerceAtLeast(1)
    val effectiveFraction = if (isScrubbing) {
        scrubFraction.coerceIn(0f, 1f)
    } else {
        (firstVisibleIndex.toFloat() / maxIndex).coerceIn(0f, 1f)
    }
    val activeIndex = if (isScrubbing) {
        (effectiveFraction * maxIndex).roundToInt().coerceIn(0, maxIndex)
    } else {
        firstVisibleIndex.coerceIn(0, maxIndex)
    }
    val activeLetter = entries.getOrNull(activeIndex)?.let { titleJumpBucket(it.title) } ?: "#"

    var lastHapticLetter by remember { mutableStateOf<String?>(null) }
    LaunchedEffect(isScrubbing, activeLetter) {
        if (!isScrubbing) {
            lastHapticLetter = null
        } else if (lastHapticLetter != activeLetter) {
            lastHapticLetter = activeLetter
            haptics.tap()
        }
    }

    LaunchedEffect(isScrubbing, activeIndex) {
        if (isScrubbing) {
            onScrubToIndex(activeIndex)
        }
    }

    val thumbHeightPx = remember(density) { with(density) { 40.dp.toPx() } }
    val bubbleSizePx = remember(density) { with(density) { 54.dp.toPx() } }

    val bubbleFadeIn = motionScheme.fastEffectsSpec<Float>()
    val bubbleFadeOut = motionScheme.fastEffectsSpec<Float>()
    val bubbleScaleIn = motionScheme.fastSpatialSpec<Float>()
    val bubbleScaleOut = motionScheme.fastSpatialSpec<Float>()

    Box(
        modifier = modifier
            .width(96.dp)
            .onSizeChanged { trackHeightPx = it.height },
        contentAlignment = Alignment.TopEnd
    ) {
        val travelRange = (trackHeightPx - thumbHeightPx).coerceAtLeast(0f)
        val thumbY = travelRange * effectiveFraction
        val bubbleY = (thumbY - (bubbleSizePx - thumbHeightPx) / 2f)
            .coerceIn(0f, (trackHeightPx - bubbleSizePx).coerceAtLeast(0f))

        AnimatedVisibility(
            visible = showBubble,
            enter = fadeIn(bubbleFadeIn) + scaleIn(initialScale = 0.6f, animationSpec = bubbleScaleIn),
            exit = fadeOut(bubbleFadeOut) + scaleOut(targetScale = 0.6f, animationSpec = bubbleScaleOut),
            modifier = Modifier
                .offset(x = (-14).dp)
                .graphicsLayer { translationY = bubbleY }
        ) {
            Surface(
                shape = RoundedCornerShape(
                    topStart = 28.dp,
                    topEnd = 28.dp,
                    bottomStart = 28.dp,
                    bottomEnd = 10.dp
                ),
                color = if (isScrubbing) {
                    MaterialTheme.colorScheme.primaryContainer
                } else {
                    MaterialTheme.colorScheme.tertiaryContainer
                },
                contentColor = if (isScrubbing) {
                    MaterialTheme.colorScheme.onPrimaryContainer
                } else {
                    MaterialTheme.colorScheme.onTertiaryContainer
                },
                shadowElevation = 4.dp,
                modifier = Modifier.size(54.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    AnimatedContent(
                        targetState = activeLetter,
                        transitionSpec = {
                            fadeIn(bubbleFadeIn).togetherWith(fadeOut(bubbleFadeOut))
                        },
                        label = "scrubber_letter_morph"
                    ) { letter ->
                        Text(
                            text = letter,
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold,
                                fontFeatureSettings = "tnum"
                            ),
                            maxLines = 1,
                            softWrap = false
                        )
                    }
                }
            }
        }

        Box(
            modifier = Modifier
                .width(30.dp)
                .fillMaxHeight()
                .pointerInput(entries.size, trackHeightPx) {
                    if (trackHeightPx <= 0 || entries.isEmpty()) return@pointerInput
                    awaitEachGesture {
                        val down = awaitFirstDown(requireUnconsumed = false)
                        isScrubbing = true
                        scrubFraction = ((down.position.y - thumbHeightPx / 2f) /
                            (trackHeightPx - thumbHeightPx).coerceAtLeast(1f))
                            .coerceIn(0f, 1f)
                        do {
                            val event = awaitPointerEvent()
                            val pointer = event.changes.firstOrNull { it.id == down.id } ?: break
                            if (pointer.pressed) {
                                pointer.consume()
                                scrubFraction = ((pointer.position.y - thumbHeightPx / 2f) /
                                    (trackHeightPx - thumbHeightPx).coerceAtLeast(1f))
                                    .coerceIn(0f, 1f)
                            }
                        } while (pointer.pressed)
                        isScrubbing = false
                    }
                }
        )
    }
}

@Composable
private fun HandleJumpScroll(
    jumpEvent: Pair<Int, Long>?,
    visibleEntries: List<MediaEntryEntity>,
    onHighlightEntry: (Long) -> Unit,
    onConsumeJump: (Int) -> Unit,
    scrollToIndex: suspend (Int) -> Unit
) {
    LaunchedEffect(jumpEvent, visibleEntries) {
        val (seq, targetId) = jumpEvent ?: return@LaunchedEffect
        val targetIndex = visibleEntries.indexOfFirst { it.id == targetId }
        if (targetIndex >= 0) {
            onHighlightEntry(targetId)
            onConsumeJump(seq)
            scrollToIndex(targetIndex)
        }
    }
}

@Composable
private fun TopWavyHeader(
    progress: Float,
    doneCount: Int,
    totalCount: Int,
    celebrationCount: Int,
    selectedCategory: String,
    statusNotice: String?,
    isCompact: Boolean,
    onSelectCategory: (String) -> Unit,
    onExpandHeader: () -> Unit,
    onOpenOverview: () -> Unit,
    modifier: Modifier = Modifier
) {
    val motionScheme = MaterialTheme.motionScheme
    val isComplete = totalCount > 0 && doneCount == totalCount
    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = motionScheme.defaultEffectsSpec(),
        label = "category_progress"
    )
    val progressColor by animateColorAsState(
        targetValue = if (isComplete) {
            MaterialTheme.colorScheme.tertiary
        } else {
            MaterialTheme.colorScheme.primary
        },
        animationSpec = motionScheme.defaultEffectsSpec(),
        label = "category_progress_color"
    )
    val counterBg by animateColorAsState(
        targetValue = if (isComplete) {
            MaterialTheme.colorScheme.tertiaryContainer
        } else {
            MaterialTheme.colorScheme.surfaceContainerHigh
        },
        animationSpec = motionScheme.defaultEffectsSpec(),
        label = "counter_bg_color"
    )
    val counterFg by animateColorAsState(
        targetValue = if (isComplete) {
            MaterialTheme.colorScheme.onTertiaryContainer
        } else {
            MaterialTheme.colorScheme.onSurfaceVariant
        },
        animationSpec = motionScheme.defaultEffectsSpec(),
        label = "counter_fg_color"
    )

    val badgeScaleIn = motionScheme.defaultSpatialSpec<Float>()
    var handledCelebration by remember { mutableIntStateOf(celebrationCount) }
    var burstTrigger by remember { mutableIntStateOf(0) }
    val badgePopScale = remember { Animatable(1f) }
    LaunchedEffect(celebrationCount) {
        if (celebrationCount > handledCelebration) {
            handledCelebration = celebrationCount
            burstTrigger++
            launch {
                badgePopScale.snapTo(1.20f)
                badgePopScale.animateTo(1f, badgeScaleIn)
            }
        }
    }

    val topPadding by animateDpAsState(
        targetValue = if (isCompact) 8.dp else 12.dp,
        animationSpec = motionScheme.defaultSpatialSpec(),
        label = "header_top_pad"
    )
    val sectionSpacing by animateDpAsState(
        targetValue = if (isCompact) 0.dp else 12.dp,
        animationSpec = motionScheme.defaultSpatialSpec(),
        label = "header_section_spacing"
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = topPadding)
            .animateContentSize(animationSpec = motionScheme.defaultSpatialSpec()),
        verticalArrangement = Arrangement.spacedBy(sectionSpacing)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            AnimatedVisibility(
                visible = isCompact,
                enter = expandHorizontally(motionScheme.defaultSpatialSpec()) +
                    fadeIn(motionScheme.defaultEffectsSpec()),
                exit = shrinkHorizontally(motionScheme.fastSpatialSpec()) +
                    fadeOut(motionScheme.fastEffectsSpec())
            ) {
                Surface(
                    onClick = onExpandHeader,
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = categoryIcon(selectedCategory),
                            contentDescription = "Expand categories",
                            modifier = Modifier.size(15.dp)
                        )
                        Text(
                            text = MediaCategory.label(selectedCategory),
                            style = MaterialTheme.typography.labelLarge,
                            maxLines = 1,
                            softWrap = false
                        )
                    }
                }
            }

            LinearWavyProgressIndicator(
                progress = { animatedProgress },
                modifier = Modifier.weight(1f),
                color = progressColor,
                trackColor = MaterialTheme.colorScheme.surfaceContainerHighest
            )

            AnimatedVisibility(
                visible = isCompact,
                enter = expandHorizontally(motionScheme.defaultSpatialSpec()) +
                    fadeIn(motionScheme.defaultEffectsSpec()),
                exit = shrinkHorizontally(motionScheme.fastSpatialSpec()) +
                    fadeOut(motionScheme.fastEffectsSpec())
            ) {
                HeaderStatusPill(
                    statusNotice = statusNotice,
                    doneCount = doneCount,
                    totalCount = totalCount,
                    counterBg = counterBg,
                    counterFg = counterFg,
                    popScale = badgePopScale.value,
                    onOpenOverview = onOpenOverview,
                    compact = true
                )
            }
        }

        AnimatedVisibility(
            visible = !isCompact,
            enter = expandVertically(motionScheme.defaultSpatialSpec()) +
                fadeIn(motionScheme.defaultEffectsSpec()),
            exit = shrinkVertically(motionScheme.fastSpatialSpec()) +
                fadeOut(motionScheme.fastEffectsSpec())
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                CategoryButtonGroup(
                    selectedCategory = selectedCategory,
                    onSelectCategory = onSelectCategory
                )

                Box(contentAlignment = Alignment.Center) {
                    TabCompletionBurst(
                        triggerCount = burstTrigger,
                        modifier = Modifier.requiredSize(width = 160.dp, height = 96.dp)
                    )

                    HeaderStatusPill(
                        statusNotice = statusNotice,
                        doneCount = doneCount,
                        totalCount = totalCount,
                        counterBg = counterBg,
                        counterFg = counterFg,
                        popScale = badgePopScale.value,
                        onOpenOverview = onOpenOverview,
                        compact = false
                    )
                }
            }
        }
    }
}

@Composable
private fun HeaderStatusPill(
    statusNotice: String?,
    doneCount: Int,
    totalCount: Int,
    counterBg: Color,
    counterFg: Color,
    popScale: Float,
    onOpenOverview: () -> Unit,
    compact: Boolean
) {
    val motionScheme = MaterialTheme.motionScheme
    val badgeFadeIn = motionScheme.defaultEffectsSpec<Float>()
    val badgeFadeOut = motionScheme.fastEffectsSpec<Float>()
    val badgeScaleIn = motionScheme.defaultSpatialSpec<Float>()
    val badgeScaleOut = motionScheme.fastSpatialSpec<Float>()
    val horizontalPad = if (compact) 11.dp else 14.dp
    val verticalPad = if (compact) 7.dp else 8.dp
    val fontSize = if (compact) 13.sp else 14.sp

    AnimatedContent(
        targetState = statusNotice,
        transitionSpec = {
            (fadeIn(badgeFadeIn) +
                scaleIn(initialScale = 0.88f, animationSpec = badgeScaleIn))
                .togetherWith(
                    fadeOut(badgeFadeOut) +
                        scaleOut(targetScale = 0.88f, animationSpec = badgeScaleOut)
                )
        },
        modifier = Modifier.graphicsLayer {
            scaleX = popScale
            scaleY = popScale
        },
        label = if (compact) "header_compact_badge" else "header_right_badge"
    ) { notice ->
        if (notice != null) {
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.secondaryContainer,
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer
            ) {
                Text(
                    text = notice,
                    style = MaterialTheme.typography.labelMedium,
                    maxLines = 1,
                    softWrap = false,
                    modifier = Modifier.padding(horizontal = horizontalPad, vertical = verticalPad)
                )
            }
        } else {
            Surface(
                onClick = onOpenOverview,
                shape = CircleShape,
                color = counterBg,
                contentColor = counterFg
            ) {
                val counterStyle = MaterialTheme.typography.labelLarge.copy(
                    fontSize = fontSize,
                    fontFeatureSettings = "tnum"
                )
                Row(
                    modifier = Modifier.padding(horizontal = horizontalPad, vertical = verticalPad),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RollingIntegerText(value = doneCount, style = counterStyle)
                    Text(
                        text = " / ",
                        style = counterStyle,
                        maxLines = 1,
                        softWrap = false
                    )
                    RollingIntegerText(value = totalCount, style = counterStyle)
                }
            }
        }
    }
}

private fun categoryIcon(category: String): ImageVector = when (category) {
    MediaCategory.SERIES -> Icons.Rounded.Tv
    MediaCategory.GAME -> Icons.Rounded.SportsEsports
    else -> Icons.Rounded.AutoAwesome
}

@Composable
private fun CategoryButtonGroup(
    selectedCategory: String,
    onSelectCategory: (String) -> Unit
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(ButtonGroupDefaults.ConnectedSpaceBetween),
        verticalAlignment = Alignment.CenterVertically
    ) {
        MediaCategory.all.forEachIndexed { index, category ->
            val selected = selectedCategory == category
            val fontFamily = rememberAnimatedOutfitFontFamily(
                targetWeight = if (selected) 720 else 450,
                label = "cat_tab_wght_$category"
            )
            val shapes = when (index) {
                0 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
                MediaCategory.all.lastIndex -> ButtonGroupDefaults.connectedTrailingButtonShapes()
                else -> ButtonGroupDefaults.connectedMiddleButtonShapes()
            }

            ToggleButton(
                checked = selected,
                onCheckedChange = { if (it) onSelectCategory(category) },
                shapes = shapes,
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                modifier = Modifier
                    .height(44.dp)
                    .semantics { role = Role.RadioButton }
            ) {
                Icon(
                    imageVector = categoryIcon(category),
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(5.dp))
                Text(
                    text = MediaCategory.label(category),
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontSize = 14.sp,
                        fontFamily = fontFamily,
                        fontWeight = FontWeight.Normal,
                        textMotion = TextMotion.Animated
                    ),
                    maxLines = 1,
                    softWrap = false
                )
            }
        }
    }
}

@Composable
private fun categoryWatermarkShape(category: String) = when (category) {
    MediaCategory.SERIES -> MaterialShapes.SoftBurst.toShape()
    MediaCategory.GAME -> MaterialShapes.Clover4Leaf.toShape()
    else -> MaterialShapes.Sunny.toShape()
}

@Composable
private fun MediaEntryCard(
    entry: MediaEntryEntity,
    fontStyle: AppFontStyle,
    isGrid: Boolean,
    isHighlighted: Boolean = false,
    edgeScaleProvider: () -> Float = { 1f },
    onToggleDone: () -> Unit,
    onLongPress: () -> Unit,
    modifier: Modifier = Modifier
) {
    val motionScheme = MaterialTheme.motionScheme
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val pressScale by animateFloatAsState(
        targetValue = if (isPressed) 0.965f else 1f,
        animationSpec = motionScheme.fastSpatialSpec(),
        label = "entry_press_scale"
    )
    val highlightScale by animateFloatAsState(
        targetValue = if (isHighlighted) 1.022f else 1f,
        animationSpec = motionScheme.defaultSpatialSpec(),
        label = "entry_jump_scale"
    )
    val cornerRadius by animateDpAsState(
        targetValue = when {
            entry.isDone -> 32.dp
            isGrid -> 26.dp
            else -> 22.dp
        },
        animationSpec = motionScheme.defaultSpatialSpec(),
        label = "entry_corner_morph"
    )
    val containerColor by animateColorAsState(
        targetValue = when {
            isHighlighted -> MaterialTheme.colorScheme.primaryContainer
            entry.isDone -> MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.72f)
            else -> MaterialTheme.colorScheme.surfaceContainerHigh
        },
        animationSpec = motionScheme.defaultEffectsSpec(),
        label = "entry_bg_color"
    )
    val borderColor by animateColorAsState(
        targetValue = when {
            isHighlighted -> MaterialTheme.colorScheme.primary
            entry.isDone -> MaterialTheme.colorScheme.tertiary.copy(alpha = 0.45f)
            else -> Color.Transparent
        },
        animationSpec = motionScheme.defaultEffectsSpec(),
        label = "entry_border_color"
    )
    val borderWidth by animateDpAsState(
        targetValue = if (isHighlighted) 2.dp else 1.25.dp,
        animationSpec = motionScheme.fastSpatialSpec(),
        label = "entry_border_width"
    )
    val titleColor by animateColorAsState(
        targetValue = when {
            isHighlighted -> MaterialTheme.colorScheme.onPrimaryContainer
            entry.isDone -> MaterialTheme.colorScheme.onTertiaryContainer
            else -> MaterialTheme.colorScheme.onSurface
        },
        animationSpec = motionScheme.defaultEffectsSpec(),
        label = "entry_title_color"
    )

    var wasDone by remember(entry.id) { mutableStateOf(entry.isDone) }
    var burstTrigger by remember(entry.id) { mutableIntStateOf(0) }
    LaunchedEffect(entry.isDone) {
        if (!wasDone && entry.isDone) {
            burstTrigger++
        }
        wasDone = entry.isDone
    }

    val iconPop = remember(entry.id) { Animatable(1f) }
    var iconInitDone by remember(entry.id) { mutableStateOf(false) }
    LaunchedEffect(entry.isDone) {
        if (!iconInitDone) {
            iconInitDone = true
        } else {
            iconPop.snapTo(if (entry.isDone) 1.28f else 0.86f)
            iconPop.animateTo(1f, motionScheme.defaultSpatialSpec())
        }
    }

    val seasonValue = entry.season?.takeIf { it > 0 && entry.category != MediaCategory.GAME }

    val checkmarkControl: @Composable () -> Unit = {
        Box(
            modifier = Modifier.size(32.dp),
            contentAlignment = Alignment.Center
        ) {
            DoneShapeBurst(
                triggerCount = burstTrigger,
                modifier = Modifier.requiredSize(72.dp)
            )
            ExpressiveIconMorph(
                targetState = entry.isDone,
                modifier = Modifier.graphicsLayer {
                    scaleX = iconPop.value
                    scaleY = iconPop.value
                },
                label = "entry_done_icon_${entry.id}"
            ) { done ->
                Icon(
                    imageVector = if (done) {
                        Icons.Rounded.CheckCircle
                    } else {
                        Icons.Rounded.RadioButtonUnchecked
                    },
                    contentDescription = if (done) "Done" else "Not done",
                    tint = if (done) {
                        MaterialTheme.colorScheme.tertiary
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.52f)
                    },
                    modifier = Modifier.size(22.dp)
                )
            }
        }
    }

    Surface(
        shape = RoundedCornerShape(cornerRadius),
        color = containerColor,
        border = BorderStroke(borderWidth, borderColor),
        modifier = modifier
            .fillMaxWidth()
            .graphicsLayer {
                val finalScale = pressScale * highlightScale * edgeScaleProvider()
                scaleX = finalScale
                scaleY = finalScale
            }
    ) {
        val clickModifier = Modifier.combinedClickable(
            interactionSource = interactionSource,
            indication = LocalIndication.current,
            onClick = onToggleDone,
            onLongClick = onLongPress
        )
        val targetWeight = when {
            isPressed -> 780
            entry.isDone -> 640
            else -> 540
        }

        if (isGrid) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .then(clickModifier)
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AnimatedEntryTitle(
                    title = entry.title,
                    japaneseTitle = entry.japaneseTitle,
                    fontStyle = fontStyle,
                    targetWeight = targetWeight,
                    baseFontSizeSp = 17f,
                    color = titleColor,
                    maxLines = 5,
                    label = "entry_title_${entry.id}"
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (seasonValue != null) {
                        SeasonPill(
                            season = seasonValue,
                            isDone = entry.isDone
                        )
                    } else {
                        Spacer(modifier = Modifier.width(1.dp))
                    }
                    checkmarkControl()
                }
            }
        } else {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .then(clickModifier)
                    .padding(horizontal = 20.dp, vertical = 18.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AnimatedEntryTitle(
                    title = entry.title,
                    japaneseTitle = entry.japaneseTitle,
                    fontStyle = fontStyle,
                    targetWeight = targetWeight,
                    baseFontSizeSp = 17.5f,
                    color = titleColor,
                    maxLines = 5,
                    label = "entry_title_${entry.id}",
                    modifier = Modifier.weight(1f)
                )

                if (seasonValue != null) {
                    SeasonPill(
                        season = seasonValue,
                        isDone = entry.isDone
                    )
                }
                checkmarkControl()
            }
        }
    }
}

@Composable
private fun SeasonPill(
    season: Int,
    isDone: Boolean,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = CircleShape,
        color = if (isDone) {
            MaterialTheme.colorScheme.surface.copy(alpha = 0.65f)
        } else {
            MaterialTheme.colorScheme.secondaryContainer
        },
        contentColor = if (isDone) {
            MaterialTheme.colorScheme.onSurface
        } else {
            MaterialTheme.colorScheme.onSecondaryContainer
        },
        modifier = modifier
    ) {
        Text(
            text = "S$season",
            style = MaterialTheme.typography.labelMedium.copy(
                fontFeatureSettings = "tnum"
            ),
            maxLines = 1,
            softWrap = false,
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
        )
    }
}

private fun adaptiveTitleSizeSp(baseSp: Float, length: Int): Float = when {
    length <= 16 -> baseSp
    length <= 28 -> (baseSp - 1.5f).coerceAtLeast(15f)
    length <= 44 -> (baseSp - 3.0f).coerceAtLeast(14f)
    else -> (baseSp - 4.5f).coerceAtLeast(13.5f)
}

@Composable
private fun AnimatedEntryTitle(
    title: String,
    japaneseTitle: String,
    fontStyle: AppFontStyle,
    targetWeight: Int,
    baseFontSizeSp: Float,
    color: Color,
    maxLines: Int,
    label: String,
    modifier: Modifier = Modifier
) {
    val motionScheme = MaterialTheme.motionScheme
    val fadeInSpec = motionScheme.defaultEffectsSpec<Float>()
    val fadeOutSpec = motionScheme.fastEffectsSpec<Float>()
    val scaleInSpec = motionScheme.defaultSpatialSpec<Float>()
    val scaleOutSpec = motionScheme.fastSpatialSpec<Float>()
    val adaptedTitleSp = adaptiveTitleSizeSp(baseFontSizeSp, title.length)
    val adaptedJpSp = when {
        japaneseTitle.length <= 12 -> (adaptedTitleSp - 3.5f).coerceAtLeast(12.5f)
        japaneseTitle.length <= 22 -> (adaptedTitleSp - 4.0f).coerceAtLeast(12f)
        else -> (adaptedTitleSp - 4.5f).coerceAtLeast(11.5f)
    }

    AnimatedContent(
        targetState = fontStyle,
        contentAlignment = Alignment.CenterStart,
        transitionSpec = {
            (fadeIn(fadeInSpec) + scaleIn(initialScale = 0.94f, animationSpec = scaleInSpec))
                .togetherWith(
                    fadeOut(fadeOutSpec) + scaleOut(targetScale = 1.04f, animationSpec = scaleOutSpec)
                )
                .using(SizeTransform(clip = false))
        },
        modifier = modifier,
        label = label
    ) { activeFont ->
        val style = rememberEntryTitleTextStyle(
            title = title,
            fontStyle = activeFont,
            targetWeight = targetWeight,
            label = "${label}_wght"
        ).copy(
            fontSize = adaptedTitleSp.sp,
            lineHeight = (adaptedTitleSp + 5f).sp
        )
        Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
            Text(
                text = title,
                style = style,
                color = color,
                maxLines = maxLines,
                overflow = TextOverflow.Ellipsis
            )
            if (japaneseTitle.isNotBlank()) {
                Text(
                    text = japaneseTitle,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontFamily = japaneseFontFor(activeFont),
                        fontSize = adaptedJpSp.sp,
                        lineHeight = (adaptedJpSp + 4.5f).sp,
                        localeList = JapaneseLocale
                    ),
                    color = color.copy(alpha = 0.72f),
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun EmptyCategoryState(
    category: String,
    fontStyle: AppFontStyle,
    hasAnyInCategory: Boolean,
    statusFilter: StatusFilter,
    searchQuery: String,
    onAddClick: () -> Unit,
    bottomClearance: androidx.compose.ui.unit.Dp,
    modifier: Modifier = Modifier
) {
    val badgeShape = categoryWatermarkShape(category)
    val singular = MediaCategory.singular(category)
    val filterLabel = when {
        statusFilter == StatusFilter.ACTIVE && category == MediaCategory.GAME -> "To Play"
        else -> statusFilter.label
    }
    val headline = when {
        searchQuery.isNotBlank() -> "No matches for \"${searchQuery.trim()}\""
        hasAnyInCategory -> "Nothing under $filterLabel"
        else -> "No $singular added yet"
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(bottom = bottomClearance),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Surface(
                shape = badgeShape,
                color = MaterialTheme.colorScheme.tertiaryContainer,
                contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
                modifier = Modifier.size(92.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    val badgeFont = if (fontStyle == AppFontStyle.KIWI) {
                        KiwiMaruFontFamily
                    } else {
                        WdxlLubrifontFamily
                    }
                    ExpressiveIconMorph(
                        targetState = fontStyle,
                        label = "empty_badge_font_morph"
                    ) { _ ->
                        Text(
                            text = "記",
                            style = MaterialTheme.typography.displaySmall.copy(
                                fontFamily = badgeFont
                            )
                        )
                    }
                }
            }

            Text(
                text = headline,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )

            if (!hasAnyInCategory && searchQuery.isBlank()) {
                FilledTonalButton(
                    onClick = onAddClick,
                    shapes = ButtonDefaults.shapes(),
                    contentPadding = PaddingValues(horizontal = 22.dp, vertical = 12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Add,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Add $singular",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}

@Composable
private fun ThumbZoneFloatingDock(
    expanded: Boolean,
    isGridLayout: Boolean,
    statusFilter: StatusFilter,
    fontStyle: AppFontStyle,
    themeMode: AppThemeMode,
    searchOpen: Boolean,
    onToggleSearch: () -> Unit,
    onToggleLayout: () -> Unit,
    onCycleFilter: () -> Unit,
    onCycleFont: () -> Unit,
    onCycleTheme: () -> Unit,
    onOpenAdd: () -> Unit,
    modifier: Modifier = Modifier
) {
    val iconScaleIn = MaterialTheme.motionScheme.defaultSpatialSpec<Float>()

    val fontIconScale = remember { Animatable(1f) }
    val fontIconTilt = remember { Animatable(0f) }
    var fontInitDone by remember { mutableStateOf(false) }
    LaunchedEffect(fontStyle) {
        if (!fontInitDone) {
            fontInitDone = true
        } else {
            launch {
                fontIconScale.snapTo(1.22f)
                fontIconScale.animateTo(1f, iconScaleIn)
            }
            launch {
                fontIconTilt.snapTo(-16f)
                fontIconTilt.animateTo(0f, iconScaleIn)
            }
        }
    }

    var previousTheme by remember { mutableStateOf(themeMode) }
    var themeSpinTarget by remember { mutableFloatStateOf(0f) }
    LaunchedEffect(themeMode) {
        if (previousTheme != themeMode) {
            previousTheme = themeMode
            themeSpinTarget += 180f
        }
    }
    val themeSpin by animateFloatAsState(
        targetValue = themeSpinTarget,
        animationSpec = iconScaleIn,
        label = "kiroku_theme_spin"
    )

    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        HorizontalFloatingToolbar(
            expanded = expanded,
            colors = FloatingToolbarDefaults.vibrantFloatingToolbarColors(),
            floatingActionButton = {
                FloatingToolbarDefaults.VibrantFloatingActionButton(
                    onClick = onOpenAdd
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Add,
                        contentDescription = "Add entry"
                    )
                }
            }
        ) {
            IconButton(
                onClick = onToggleSearch,
                modifier = Modifier.size(44.dp)
            ) {
                ExpressiveIconMorph(
                    targetState = searchOpen,
                    label = "toolbar_search_morph"
                ) { open ->
                    Icon(
                        imageVector = if (open) Icons.Rounded.Close else Icons.Rounded.Search,
                        contentDescription = "Search"
                    )
                }
            }

            IconButton(
                onClick = onToggleLayout,
                modifier = Modifier.size(44.dp)
            ) {
                ExpressiveIconMorph(
                    targetState = isGridLayout,
                    label = "toolbar_layout_morph"
                ) { grid ->
                    Icon(
                        imageVector = if (grid) Icons.Rounded.ViewAgenda else Icons.Rounded.GridView,
                        contentDescription = if (grid) "Switch to list view" else "Switch to grid view"
                    )
                }
            }

            IconButton(
                onClick = onCycleFilter,
                modifier = Modifier.size(44.dp)
            ) {
                ExpressiveIconMorph(
                    targetState = statusFilter,
                    label = "toolbar_filter_morph"
                ) { filter ->
                    val filterIcon = when (filter) {
                        StatusFilter.ALL -> Icons.Rounded.FilterList
                        StatusFilter.ACTIVE -> Icons.Rounded.RadioButtonUnchecked
                        StatusFilter.DONE -> Icons.Rounded.CheckCircle
                    }
                    Icon(
                        imageVector = filterIcon,
                        contentDescription = "Cycle status filter"
                    )
                }
            }

            IconButton(
                onClick = onCycleFont,
                modifier = Modifier.size(44.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Translate,
                    contentDescription = "Cycle font style",
                    modifier = Modifier.graphicsLayer {
                        scaleX = fontIconScale.value
                        scaleY = fontIconScale.value
                        rotationZ = fontIconTilt.value
                    }
                )
            }

            IconButton(
                onClick = onCycleTheme,
                modifier = Modifier.size(44.dp)
            ) {
                ExpressiveIconMorph(
                    targetState = themeMode,
                    modifier = Modifier.graphicsLayer { rotationZ = themeSpin },
                    label = "toolbar_theme_morph"
                ) { mode ->
                    val themeIcon = when (mode) {
                        AppThemeMode.AUTO -> Icons.Rounded.BrightnessAuto
                        AppThemeMode.LIGHT -> Icons.Rounded.LightMode
                        AppThemeMode.DARK -> Icons.Rounded.DarkMode
                    }
                    Icon(
                        imageVector = themeIcon,
                        contentDescription = "Cycle theme (Auto / Light / Dark)"
                    )
                }
            }
        }
    }
}

@Composable
private fun EntryEditorBottomSheet(
    editingEntry: MediaEntryEntity?,
    allEntries: List<MediaEntryEntity>,
    defaultCategory: String,
    fontStyle: AppFontStyle,
    onDismiss: () -> Unit,
    onAdd: (String, String, Int?, String) -> Unit,
    onSaveEdit: (MediaEntryEntity, String, String, Int?, String) -> Unit,
    onDelete: (MediaEntryEntity) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val haptics = rememberPixelHaptics()
    val motionScheme = MaterialTheme.motionScheme
    val isEditing = editingEntry != null
    var title by remember(editingEntry?.id) {
        mutableStateOf(editingEntry?.title.orEmpty())
    }
    var japaneseTitle by remember(editingEntry?.id) {
        mutableStateOf(editingEntry?.japaneseTitle.orEmpty())
    }
    var category by remember(editingEntry?.id, defaultCategory) {
        mutableStateOf(editingEntry?.category ?: defaultCategory)
    }
    var season by remember(editingEntry?.id) {
        mutableStateOf(editingEntry?.season)
    }
    val focusRequester = remember { FocusRequester() }
    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
        unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
        focusedBorderColor = MaterialTheme.colorScheme.tertiary,
        unfocusedBorderColor = Color.Transparent,
        errorContainerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.45f),
        errorBorderColor = MaterialTheme.colorScheme.error
    )

    val resolvedSeason = if (category == MediaCategory.GAME) null else season?.takeIf { it > 0 }
    val normalizedTitle = title.trim()
    val isDuplicate = normalizedTitle.isNotEmpty() && allEntries.any { existing ->
        existing.id != editingEntry?.id &&
            existing.category == category &&
            existing.season == resolvedSeason &&
            existing.title.trim().equals(normalizedTitle, ignoreCase = true)
    }

    LaunchedEffect(editingEntry?.id) {
        delay(100L)
        focusRequester.requestFocus()
    }

    val submit: () -> Unit = {
        if (title.isNotBlank() && !isDuplicate) {
            if (editingEntry != null) {
                onSaveEdit(editingEntry, title, japaneseTitle, resolvedSeason, category)
            } else {
                onAdd(title, japaneseTitle, resolvedSeason, category)
            }
        }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .imePadding()
                .padding(horizontal = 24.dp)
                .padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = if (isEditing) "Edit" else "Add",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )

            CategoryButtonGroup(
                selectedCategory = category,
                onSelectCategory = { category = it }
            )

            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                singleLine = true,
                isError = isDuplicate,
                shape = MaterialTheme.shapes.large,
                label = { Text("Name") },
                textStyle = rememberEntryTitleTextStyle(
                    title = title,
                    fontStyle = fontStyle,
                    targetWeight = 540,
                    label = "editor_title_wght"
                ),
                colors = fieldColors,
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Words,
                    imeAction = ImeAction.Next
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .focusRequester(focusRequester)
            )

            AnimatedVisibility(
                visible = isDuplicate,
                enter = fadeIn(motionScheme.defaultEffectsSpec()) +
                    slideInVertically(motionScheme.defaultSpatialSpec()) { -it / 3 },
                exit = fadeOut(motionScheme.fastEffectsSpec()) +
                    slideOutVertically(motionScheme.fastSpatialSpec()) { -it / 3 }
            ) {
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.errorContainer,
                    contentColor = MaterialTheme.colorScheme.onErrorContainer
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Info,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        val seasonSuffix = if (resolvedSeason != null) " · S$resolvedSeason" else ""
                        Text(
                            text = "Already in ${MediaCategory.label(category)}$seasonSuffix",
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                }
            }

            OutlinedTextField(
                value = japaneseTitle,
                onValueChange = { japaneseTitle = it },
                singleLine = true,
                shape = MaterialTheme.shapes.large,
                label = { Text("Japanese name") },
                textStyle = MaterialTheme.typography.titleMedium.copy(
                    fontFamily = japaneseFontFor(fontStyle),
                    fontWeight = FontWeight.Normal,
                    localeList = JapaneseLocale
                ),
                colors = fieldColors,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(onDone = { submit() }),
                modifier = Modifier.fillMaxWidth()
            )

            AnimatedVisibility(
                visible = category != MediaCategory.GAME,
                enter = fadeIn(motionScheme.defaultEffectsSpec()) +
                    slideInVertically(motionScheme.defaultSpatialSpec()) { -it / 3 },
                exit = fadeOut(motionScheme.fastEffectsSpec()) +
                    slideOutVertically(motionScheme.fastSpatialSpec()) { -it / 3 }
            ) {
                SeasonNumberToggle(
                    season = season,
                    onSeasonChange = { next ->
                        haptics.tap()
                        season = next
                    }
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (editingEntry != null) {
                    FilledTonalIconButton(
                        onClick = { onDelete(editingEntry) },
                        colors = IconButtonDefaults.filledTonalIconButtonColors(
                            containerColor = MaterialTheme.colorScheme.errorContainer,
                            contentColor = MaterialTheme.colorScheme.onErrorContainer
                        ),
                        modifier = Modifier.size(52.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.DeleteOutline,
                            contentDescription = "Delete entry"
                        )
                    }
                }

                FilledTonalButton(
                    onClick = onDismiss,
                    shapes = ButtonDefaults.shapes(),
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp)
                ) {
                    Text(
                        text = "Cancel",
                        style = MaterialTheme.typography.labelLarge
                    )
                }

                Button(
                    onClick = submit,
                    enabled = title.isNotBlank() && !isDuplicate,
                    shapes = ButtonDefaults.shapes(),
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp)
                ) {
                    Text(
                        text = if (isEditing) "Save" else "Add",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}

@Composable
private fun SeasonNumberToggle(
    season: Int?,
    onSeasonChange: (Int?) -> Unit
) {
    val active = season != null
    val displayWeight = rememberAnimatedOutfitFontFamily(
        targetWeight = if (active) 700 else 500,
        label = "season_toggle_wght"
    )

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Season",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(ButtonGroupDefaults.ConnectedSpaceBetween),
            verticalAlignment = Alignment.CenterVertically
        ) {
            ToggleButton(
                checked = false,
                enabled = active,
                onCheckedChange = {
                    val current = season ?: return@ToggleButton
                    onSeasonChange(if (current > 1) current - 1 else null)
                },
                shapes = ButtonGroupDefaults.connectedLeadingButtonShapes(),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                modifier = Modifier.height(44.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Remove,
                    contentDescription = "Decrease season",
                    modifier = Modifier.size(18.dp)
                )
            }

            ToggleButton(
                checked = active,
                onCheckedChange = { checked ->
                    onSeasonChange(if (checked) 1 else null)
                },
                shapes = ButtonGroupDefaults.connectedMiddleButtonShapes(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                modifier = Modifier.height(44.dp)
            ) {
                val labelStyle = MaterialTheme.typography.labelLarge.copy(
                    fontSize = 15.sp,
                    fontFamily = displayWeight,
                    fontWeight = FontWeight.Normal,
                    fontFeatureSettings = "tnum",
                    textMotion = TextMotion.Animated
                )
                if (season == null) {
                    Text(
                        text = "Off",
                        style = labelStyle,
                        maxLines = 1,
                        softWrap = false
                    )
                } else {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "S",
                            style = labelStyle,
                            maxLines = 1,
                            softWrap = false
                        )
                        RollingIntegerText(
                            value = season,
                            style = labelStyle
                        )
                    }
                }
            }

            ToggleButton(
                checked = false,
                onCheckedChange = {
                    onSeasonChange((season ?: 0) + 1)
                },
                shapes = ButtonGroupDefaults.connectedTrailingButtonShapes(),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                modifier = Modifier.height(44.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Add,
                    contentDescription = "Increase season",
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
private fun RollingIntegerText(
    value: Int,
    style: TextStyle,
    modifier: Modifier = Modifier
) {
    val digits = value.toString()
    val motionScheme = MaterialTheme.motionScheme
    val widthSpec = motionScheme.defaultSpatialSpec<IntSize>()
    val slideSpec = motionScheme.defaultSpatialSpec<IntOffset>()
    val fadeInSpec = motionScheme.defaultEffectsSpec<Float>()
    val fadeOutSpec = motionScheme.fastEffectsSpec<Float>()

    Row(
        modifier = modifier.animateContentSize(animationSpec = widthSpec),
        verticalAlignment = Alignment.CenterVertically
    ) {
        digits.forEachIndexed { index, ch ->
            val placeFromRight = digits.length - 1 - index
            key(placeFromRight) {
                AnimatedContent(
                    targetState = ch to value,
                    contentKey = { it.first },
                    contentAlignment = Alignment.Center,
                    transitionSpec = {
                        val increasing = targetState.second >= initialState.second
                        val enter = slideInVertically(slideSpec) { h ->
                            if (increasing) h else -h
                        } + fadeIn(fadeInSpec)
                        val exit = slideOutVertically(slideSpec) { h ->
                            if (increasing) -h else h
                        } + fadeOut(fadeOutSpec)
                        enter.togetherWith(exit).using(SizeTransform(clip = true))
                    },
                    label = "kiroku_digit_$placeFromRight"
                ) { (digitChar, _) ->
                    Text(
                        text = digitChar.toString(),
                        style = style,
                        maxLines = 1,
                        softWrap = false
                    )
                }
            }
        }
    }
}

@Composable
private fun <T> ExpressiveIconMorph(
    targetState: T,
    label: String,
    modifier: Modifier = Modifier,
    content: @Composable (T) -> Unit
) {
    val motionScheme = MaterialTheme.motionScheme
    val fadeInSpec = motionScheme.defaultEffectsSpec<Float>()
    val fadeOutSpec = motionScheme.fastEffectsSpec<Float>()
    val scaleInSpec = motionScheme.defaultSpatialSpec<Float>()
    val scaleOutSpec = motionScheme.fastSpatialSpec<Float>()

    AnimatedContent(
        targetState = targetState,
        contentAlignment = Alignment.Center,
        transitionSpec = {
            (fadeIn(fadeInSpec) + scaleIn(initialScale = 0.55f, animationSpec = scaleInSpec))
                .togetherWith(
                    fadeOut(fadeOutSpec) + scaleOut(targetScale = 0.55f, animationSpec = scaleOutSpec)
                )
                .using(SizeTransform(clip = false))
        },
        modifier = modifier,
        label = label
    ) { state ->
        content(state)
    }
}

@Composable
private fun OverviewJumpBottomSheet(
    uiState: KirokuUiState,
    onSelectCategory: (String) -> Unit,
    onJumpToEntry: (MediaEntryEntity) -> Unit,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val motionScheme = MaterialTheme.motionScheme
    val activeCategory = uiState.selectedCategory

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(bottom = 26.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Overview",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                ) {
                    val totalStyle = MaterialTheme.typography.labelLarge.copy(
                        fontSize = 13.sp,
                        fontFeatureSettings = "tnum"
                    )
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RollingIntegerText(value = uiState.overallDoneCount, style = totalStyle)
                        Text(
                            text = " / ",
                            style = totalStyle,
                            maxLines = 1,
                            softWrap = false
                        )
                        RollingIntegerText(value = uiState.overallTotalCount, style = totalStyle)
                    }
                }
            }

            OverviewCategoryRibbon(
                uiState = uiState,
                onSelectCategory = onSelectCategory
            )

            AnimatedContent(
                targetState = activeCategory,
                transitionSpec = {
                    (fadeIn(motionScheme.defaultEffectsSpec()) +
                        scaleIn(initialScale = 0.96f, animationSpec = motionScheme.defaultSpatialSpec()))
                        .togetherWith(
                            fadeOut(motionScheme.fastEffectsSpec()) +
                                scaleOut(targetScale = 0.96f, animationSpec = motionScheme.fastSpatialSpec())
                        )
                        .using(SizeTransform(clip = false))
                },
                label = "overview_az_category"
            ) { category ->
                val categoryEntries = remember(uiState.allEntries, category) {
                    uiState.allEntries.filter { it.category == category }
                }
                val filteredEntries = remember(categoryEntries, uiState.statusFilter) {
                    categoryEntries.filter { it.matchesStatusFilter(uiState.statusFilter) }
                }
                val jumpSource = filteredEntries.ifEmpty { categoryEntries }
                val firstMatchByBucket = remember(jumpSource) {
                    buildMap {
                        for (entry in jumpSource) {
                            putIfAbsent(titleJumpBucket(entry.title), entry)
                        }
                    }
                }
                val hasPendingByBucket = remember(jumpSource) {
                    buildSet {
                        for (entry in jumpSource) {
                            if (!entry.isDone) add(titleJumpBucket(entry.title))
                        }
                    }
                }
                val scopeLabel = when {
                    filteredEntries.isEmpty() && categoryEntries.isNotEmpty() ->
                        "All · ${categoryEntries.size}"
                    uiState.statusFilter == StatusFilter.ACTIVE ->
                        "${if (category == MediaCategory.GAME) "To Play" else "To Watch"} · ${jumpSource.size}"
                    uiState.statusFilter == StatusFilter.DONE ->
                        "Done · ${jumpSource.size}"
                    else -> "${jumpSource.size} ${MediaCategory.label(category).lowercase()}"
                }

                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Jump A–Z",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.surfaceContainerHigh,
                            contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                        ) {
                            Text(
                                text = scopeLabel,
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontFeatureSettings = "tnum"
                                ),
                                maxLines = 1,
                                softWrap = false,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }
                    }

                    if (jumpSource.isEmpty()) {
                        Text(
                            text = "No ${MediaCategory.singular(category)} added yet",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 18.dp)
                        )
                    } else {
                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            JUMP_INDEX_BUCKETS.forEach { bucket ->
                                val targetEntry = firstMatchByBucket[bucket]
                                JumpIndexPill(
                                    label = bucket,
                                    enabled = targetEntry != null,
                                    hasPending = bucket in hasPendingByBucket,
                                    onClick = {
                                        if (targetEntry != null) {
                                            onJumpToEntry(targetEntry)
                                        }
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun OverviewCategoryRibbon(
    uiState: KirokuUiState,
    onSelectCategory: (String) -> Unit
) {
    val motionScheme = MaterialTheme.motionScheme
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        MediaCategory.all.forEach { category ->
            val selected = uiState.selectedCategory == category
            val (done, total) = uiState.categoryProgress(category)
            val isComplete = total > 0 && done == total
            val progress = if (total == 0) 0f else (done.toFloat() / total).coerceIn(0f, 1f)

            val cardWeight by animateFloatAsState(
                targetValue = if (selected) 1.44f else 1f,
                animationSpec = motionScheme.defaultSpatialSpec(),
                label = "overview_cat_weight_$category"
            )
            val corner by animateDpAsState(
                targetValue = if (selected) 28.dp else 20.dp,
                animationSpec = motionScheme.defaultSpatialSpec(),
                label = "overview_cat_corner_$category"
            )
            val containerColor by animateColorAsState(
                targetValue = when {
                    selected && isComplete -> MaterialTheme.colorScheme.tertiaryContainer
                    selected -> MaterialTheme.colorScheme.primaryContainer
                    else -> MaterialTheme.colorScheme.surfaceContainerHigh
                },
                animationSpec = motionScheme.defaultEffectsSpec(),
                label = "overview_cat_bg_$category"
            )
            val contentColor by animateColorAsState(
                targetValue = when {
                    selected && isComplete -> MaterialTheme.colorScheme.onTertiaryContainer
                    selected -> MaterialTheme.colorScheme.onPrimaryContainer
                    else -> MaterialTheme.colorScheme.onSurface
                },
                animationSpec = motionScheme.defaultEffectsSpec(),
                label = "overview_cat_fg_$category"
            )
            val titleFont = rememberAnimatedOutfitFontFamily(
                targetWeight = if (selected) 720 else 520,
                label = "overview_cat_wght_$category"
            )

            Surface(
                onClick = { onSelectCategory(category) },
                shape = RoundedCornerShape(corner),
                color = containerColor,
                contentColor = contentColor,
                modifier = Modifier.weight(cardWeight)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = categoryIcon(category),
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        if (isComplete) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = "Complete",
                                modifier = Modifier.size(15.dp)
                            )
                        } else if (selected && total > 0) {
                            Text(
                                text = "${(progress * 100).toInt()}%",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFeatureSettings = "tnum"
                                ),
                                maxLines = 1,
                                softWrap = false
                            )
                        }
                    }

                    Text(
                        text = MediaCategory.label(category),
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontSize = 14.sp,
                            fontFamily = titleFont,
                            fontWeight = FontWeight.Normal,
                            textMotion = TextMotion.Animated
                        ),
                        maxLines = 1,
                        softWrap = false
                    )

                    Text(
                        text = "$done / $total",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFeatureSettings = "tnum"
                        ),
                        color = contentColor.copy(alpha = 0.78f),
                        maxLines = 1,
                        softWrap = false
                    )

                    AnimatedVisibility(visible = selected) {
                        LinearWavyProgressIndicator(
                            progress = { progress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 2.dp),
                            color = contentColor,
                            trackColor = contentColor.copy(alpha = 0.18f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun JumpIndexPill(
    label: String,
    enabled: Boolean,
    hasPending: Boolean,
    onClick: () -> Unit
) {
    val motionScheme = MaterialTheme.motionScheme
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed && enabled) 0.88f else 1f,
        animationSpec = motionScheme.fastSpatialSpec(),
        label = "jump_pill_scale_$label"
    )

    val containerColor = when {
        !enabled -> MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = 0.32f)
        hasPending -> MaterialTheme.colorScheme.primaryContainer
        else -> MaterialTheme.colorScheme.secondaryContainer
    }
    val contentColor = when {
        !enabled -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.28f)
        hasPending -> MaterialTheme.colorScheme.onPrimaryContainer
        else -> MaterialTheme.colorScheme.onSecondaryContainer
    }

    Surface(
        onClick = onClick,
        enabled = enabled,
        interactionSource = interactionSource,
        shape = RoundedCornerShape(14.dp),
        color = containerColor,
        contentColor = contentColor,
        modifier = Modifier
            .size(width = 40.dp, height = 38.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge.copy(
                    fontWeight = if (enabled) FontWeight.SemiBold else FontWeight.Normal,
                    fontFeatureSettings = "tnum"
                ),
                maxLines = 1,
                softWrap = false
            )
        }
    }
}
