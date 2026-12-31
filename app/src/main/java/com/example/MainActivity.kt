package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.Checklist
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.Checklist
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.AppTab
import com.example.ui.TradingViewModel
import com.example.ui.components.TermDetailSheet
import com.example.ui.components.TipDetailSheet
import com.example.ui.screens.CalculatorScreen
import com.example.ui.screens.ChecklistScreen
import com.example.ui.screens.GlossaryScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LearningScreen
import com.example.ui.screens.LessonReaderScreen
import com.example.ui.screens.ModuleQuizScreen
import com.example.ui.screens.StrategiesScreen
import com.example.ui.theme.DisiplinTradeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: TradingViewModel = viewModel()
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            val view = LocalView.current
            if (!view.isInEditMode) {
                SideEffect {
                    val window = (view.context as ComponentActivity).window
                    WindowCompat.getInsetsController(window, view).apply {
                        isAppearanceLightStatusBars = !uiState.darkTheme
                        isAppearanceLightNavigationBars = !uiState.darkTheme
                    }
                }
            }

            DisiplinTradeTheme(darkTheme = uiState.darkTheme) {
                DisiplinTradeApp(viewModel = viewModel)
            }
        }
    }
}

private data class NavItem(
    val tab: AppTab,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val navItems = listOf(
    NavItem(AppTab.HOME, Icons.Rounded.Home, Icons.Outlined.Home),
    NavItem(AppTab.STRATEGIES, Icons.Rounded.MenuBook, Icons.Outlined.MenuBook),
    NavItem(AppTab.CALCULATOR, Icons.Rounded.Calculate, Icons.Outlined.Calculate),
    NavItem(AppTab.CHECKLIST, Icons.Rounded.Checklist, Icons.Outlined.Checklist),
    NavItem(AppTab.GLOSSARY, Icons.Rounded.AutoStories, Icons.Outlined.AutoStories)
)

@Composable
fun DisiplinTradeApp(viewModel: TradingViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val activeLesson = uiState.activeLesson
    val activeQuizModule = uiState.activeQuizModule

    if (activeLesson != null) {
        LessonReaderScreen(
            lesson = activeLesson,
            isCompleted = activeLesson.id in uiState.completedLessonIds,
            onBack = { viewModel.closeLesson() },
            onToggleComplete = { viewModel.toggleLessonCompleted(activeLesson.id) },
            onCompleteAndNext = { next ->
                viewModel.markLessonCompleted(activeLesson.id)
                viewModel.openLesson(next)
            },
            onCompleteAndQuiz = { module ->
                viewModel.markLessonCompleted(activeLesson.id)
                viewModel.openModuleQuiz(module)
            }
        )
        return
    }

    if (activeQuizModule != null) {
        ModuleQuizScreen(
            module = activeQuizModule,
            onBack = { viewModel.closeModuleQuiz() },
            onQuizPassed = { viewModel.markQuizPassed(activeQuizModule.id) }
        )
        return
    }

    if (uiState.isLearningOpen) {
        LearningScreen(
            uiState = uiState,
            onBack = { viewModel.closeLearning() },
            onToggleModule = { viewModel.toggleExpandedModule(it) },
            onOpenLesson = { viewModel.openLesson(it) },
            onOpenQuiz = { viewModel.openModuleQuiz(it) },
            onResetProgress = { viewModel.resetLearningProgress() }
        )
        return
    }

    BackHandler(enabled = uiState.currentTab != AppTab.HOME && uiState.selectedTip == null && uiState.selectedTerm == null) {
        viewModel.selectTab(AppTab.HOME)
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        val useRail = maxWidth >= 600.dp

        if (useRail) {
            Row(modifier = Modifier.fillMaxSize()) {
                NavigationRail(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                    modifier = Modifier.windowInsetsPadding(WindowInsets.safeDrawing)
                ) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(MaterialTheme.colorScheme.primaryContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Shield,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                    navItems.forEach { item ->
                        val selected = uiState.currentTab == item.tab
                        NavigationRailItem(
                            selected = selected,
                            onClick = { viewModel.selectTab(item.tab) },
                            icon = {
                                Icon(
                                    imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                    contentDescription = item.tab.label
                                )
                            },
                            label = { Text(item.tab.label) },
                            colors = NavigationRailItemDefaults.colors(
                                selectedIconColor = MaterialTheme.colorScheme.primary,
                                indicatorColor = MaterialTheme.colorScheme.primaryContainer
                            ),
                            modifier = Modifier.testTag("nav_${item.tab.name.lowercase()}")
                        )
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    IconButton(
                        onClick = { viewModel.openLearning() },
                        modifier = Modifier.testTag("rail_learning_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.School,
                            contentDescription = "Akademi Saham Tuntas",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                    IconButton(
                        onClick = { viewModel.toggleTheme() },
                        modifier = Modifier.testTag("theme_toggle_button")
                    ) {
                        Icon(
                            imageVector = if (uiState.darkTheme) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                            contentDescription = stringResource(R.string.action_toggle_theme)
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                }

                Scaffold(
                    containerColor = MaterialTheme.colorScheme.background,
                    contentWindowInsets = WindowInsets(0, 0, 0, 0),
                    topBar = {
                        DisiplinTopBar(
                            darkTheme = uiState.darkTheme,
                            onToggleTheme = { viewModel.toggleTheme() },
                            onOpenLearning = { viewModel.openLearning() },
                            showThemeAction = false
                        )
                    }
                ) { innerPadding ->
                    AppTabContent(
                        uiState = uiState,
                        viewModel = viewModel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        } else {
            Scaffold(
                containerColor = MaterialTheme.colorScheme.background,
                contentWindowInsets = WindowInsets(0, 0, 0, 0),
                topBar = {
                    DisiplinTopBar(
                        darkTheme = uiState.darkTheme,
                        onToggleTheme = { viewModel.toggleTheme() },
                        onOpenLearning = { viewModel.openLearning() },
                        showThemeAction = true
                    )
                },
                bottomBar = {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                        windowInsets = WindowInsets.navigationBars,
                        tonalElevation = 0.dp
                    ) {
                        navItems.forEach { item ->
                            val selected = uiState.currentTab == item.tab
                            NavigationBarItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(item.tab) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                        contentDescription = item.tab.label
                                    )
                                },
                                label = {
                                    Text(
                                        text = item.tab.label,
                                        style = MaterialTheme.typography.labelSmall,
                                        maxLines = 1
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                ),
                                modifier = Modifier.testTag("nav_${item.tab.name.lowercase()}")
                            )
                        }
                    }
                }
            ) { innerPadding ->
                AppTabContent(
                    uiState = uiState,
                    viewModel = viewModel,
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
    }

    uiState.selectedTip?.let { tip ->
        TipDetailSheet(
            tip = tip,
            isBookmarked = tip.id in uiState.bookmarkedTipIds,
            onDismiss = { viewModel.closeTipDetail() },
            onToggleBookmark = { viewModel.toggleBookmark(tip.id) },
            onOpenCalculator = {
                viewModel.closeTipDetail()
                viewModel.selectTab(AppTab.CALCULATOR)
            }
        )
    }

    uiState.selectedTerm?.let { term ->
        TermDetailSheet(
            term = term,
            isBookmarked = term.id in uiState.bookmarkedTermIds,
            onDismiss = { viewModel.closeTermDetail() },
            onToggleBookmark = { viewModel.toggleTermBookmark(term.id) }
        )
    }
}

@Composable
private fun DisiplinTopBar(
    darkTheme: Boolean,
    onToggleTheme: () -> Unit,
    onOpenLearning: () -> Unit,
    showThemeAction: Boolean
) {
    Surface(
        color = MaterialTheme.colorScheme.background,
        tonalElevation = 0.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(MaterialTheme.colorScheme.primaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Shield,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(19.dp)
                    )
                }
                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    fontWeight = FontWeight.Bold
                )
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = onOpenLearning,
                    modifier = Modifier.testTag("topbar_learning_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.School,
                        contentDescription = "Akademi Saham Tuntas",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
                if (showThemeAction) {
                    IconButton(
                        onClick = onToggleTheme,
                        modifier = Modifier.testTag("theme_toggle_button")
                    ) {
                        Icon(
                            imageVector = if (darkTheme) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                            contentDescription = stringResource(R.string.action_toggle_theme),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun AppTabContent(
    uiState: com.example.ui.TradingUiState,
    viewModel: TradingViewModel,
    modifier: Modifier = Modifier
) {
    Crossfade(
        targetState = uiState.currentTab,
        label = "tab_crossfade",
        modifier = modifier.fillMaxSize()
    ) { tab ->
        when (tab) {
            AppTab.HOME -> HomeScreen(
                uiState = uiState,
                onOpenCategory = { viewModel.openStrategiesWithCategory(it) },
                onOpenTipById = { viewModel.openTipById(it) },
                onOpenTab = { viewModel.selectTab(it) },
                onOpenLearning = { viewModel.openLearning() }
            )

            AppTab.STRATEGIES -> StrategiesScreen(
                uiState = uiState,
                onCategorySelected = { viewModel.selectCategory(it) },
                onSearchChange = { viewModel.updateSearchQuery(it) },
                onTipClick = { viewModel.openTipDetail(it) },
                onToggleBookmark = { viewModel.toggleBookmark(it) }
            )

            AppTab.CALCULATOR -> CalculatorScreen(
                uiState = uiState,
                onCurrencyChange = { viewModel.setCurrency(it) },
                onCapitalChange = { viewModel.updateCapitalInput(it) },
                onRiskPercentChange = { viewModel.updateRiskPercent(it) },
                onEntryChange = { viewModel.updateEntryPrice(it) },
                onStopLossChange = { viewModel.updateStopLossPrice(it) },
                onTakeProfitChange = { viewModel.updateTakeProfitPrice(it) },
                onToggleIdxLot = { viewModel.toggleUseIdxLot(it) },
                onSimWinRateChange = { viewModel.updateSimWinRate(it) },
                onSimRewardRatioChange = { viewModel.updateSimRewardRatio(it) },
                onDrawdownChange = { viewModel.updateDrawdownPercent(it) }
            )

            AppTab.CHECKLIST -> ChecklistScreen(
                uiState = uiState,
                onCategorySelected = { viewModel.selectChecklistCategory(it) },
                onToggleItem = { viewModel.toggleChecklistItem(it) },
                onResetCategory = { viewModel.resetCurrentChecklist() },
                onEmotionSelected = { viewModel.setEmotionState(it) }
            )

            AppTab.GLOSSARY -> GlossaryScreen(
                uiState = uiState,
                onCategorySelected = { viewModel.selectGlossaryCategory(it) },
                onSearchChange = { viewModel.updateGlossarySearchQuery(it) },
                onTermClick = { viewModel.openTermDetail(it) },
                onToggleBookmark = { viewModel.toggleTermBookmark(it) }
            )
        }
    }
}
