package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.TradingPlaybookData
import com.example.data.TradingPreferencesRepository
import com.example.model.AppTab
import com.example.model.ChecklistCategory
import com.example.model.CourseLesson
import com.example.model.CourseModule
import com.example.model.EmotionState
import com.example.model.GlossaryCategory
import com.example.model.StockTerm
import com.example.model.TradingCategory
import com.example.model.TradingTip
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class TradingUiState(
    val currentTab: AppTab = AppTab.HOME,
    val darkTheme: Boolean = true,
    val selectedCategory: TradingCategory = TradingCategory.ALL,
    val searchQuery: String = "",
    val selectedTip: TradingTip? = null,
    val bookmarkedTipIds: Set<String> = emptySet(),
    val selectedGlossaryCategory: GlossaryCategory = GlossaryCategory.ALL,
    val glossarySearchQuery: String = "",
    val selectedTerm: StockTerm? = null,
    val bookmarkedTermIds: Set<String> = emptySet(),
    val isLearningOpen: Boolean = false,
    val activeLesson: CourseLesson? = null,
    val activeQuizModule: CourseModule? = null,
    val expandedModuleId: String? = "mod_1",
    val completedLessonIds: Set<String> = emptySet(),
    val passedQuizModuleIds: Set<String> = emptySet(),
    val selectedChecklistCategory: ChecklistCategory = ChecklistCategory.DAY,
    val checkedChecklistIds: Set<String> = emptySet(),
    val emotionState: EmotionState = EmotionState.CALM,
    val currency: String = "IDR",
    val capitalInput: String = "10000000",
    val riskPercent: Float = 1.0f,
    val entryPriceInput: String = "2000",
    val stopLossPriceInput: String = "1900",
    val takeProfitPriceInput: String = "2250",
    val useIdxLot: Boolean = true,
    val simWinRate: Float = 45f,
    val simRewardRatio: Float = 2.0f,
    val drawdownPercent: Float = 30f
)

class TradingViewModel(application: Application) : AndroidViewModel(application) {

    private val prefsRepo = TradingPreferencesRepository(application.applicationContext)

    private val _uiState = MutableStateFlow(TradingUiState())
    val uiState: StateFlow<TradingUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            prefsRepo.prefsFlow.collect { prefs ->
                _uiState.update { state ->
                    state.copy(
                        darkTheme = prefs.darkTheme,
                        bookmarkedTipIds = prefs.bookmarkedTipIds,
                        bookmarkedTermIds = prefs.bookmarkedTermIds,
                        completedLessonIds = prefs.completedLessonIds,
                        passedQuizModuleIds = prefs.passedQuizModuleIds,
                        checkedChecklistIds = prefs.checkedChecklistIds,
                        emotionState = emotionStatusOrDefault(prefs.emotionStatus),
                        currency = prefs.currency,
                        capitalInput = if (state.currency != prefs.currency && prefs.currency == "USD" && state.capitalInput == "10000000") {
                            "1000"
                        } else if (state.currency != prefs.currency && prefs.currency == "IDR" && state.capitalInput == "1000") {
                            "10000000"
                        } else {
                            state.capitalInput
                        }
                    )
                }
            }
        }
    }

    private fun emotionStatusOrDefault(key: String): EmotionState {
        return EmotionState.entries.find { it.key == key } ?: EmotionState.CALM
    }

    fun selectTab(tab: AppTab) {
        _uiState.update { it.copy(currentTab = tab) }
    }

    fun openStrategiesWithCategory(category: TradingCategory) {
        _uiState.update {
            it.copy(
                currentTab = AppTab.STRATEGIES,
                selectedCategory = category,
                searchQuery = ""
            )
        }
    }

    fun selectCategory(category: TradingCategory) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun openTipDetail(tip: TradingTip) {
        _uiState.update { it.copy(selectedTip = tip) }
    }

    fun openTipById(tipId: String) {
        val found = TradingPlaybookData.tips.find { it.id == tipId }
        if (found != null) {
            _uiState.update { it.copy(selectedTip = found) }
        }
    }

    fun closeTipDetail() {
        _uiState.update { it.copy(selectedTip = null) }
    }

    fun toggleTheme() {
        val next = !_uiState.value.darkTheme
        _uiState.update { it.copy(darkTheme = next) }
        viewModelScope.launch { prefsRepo.setDarkTheme(next) }
    }

    fun toggleBookmark(tipId: String) {
        _uiState.update { state ->
            val updated = if (tipId in state.bookmarkedTipIds) {
                state.bookmarkedTipIds - tipId
            } else {
                state.bookmarkedTipIds + tipId
            }
            state.copy(bookmarkedTipIds = updated)
        }
        viewModelScope.launch { prefsRepo.toggleBookmark(tipId) }
    }

    fun selectGlossaryCategory(category: GlossaryCategory) {
        _uiState.update { it.copy(selectedGlossaryCategory = category) }
    }

    fun updateGlossarySearchQuery(query: String) {
        _uiState.update { it.copy(glossarySearchQuery = query) }
    }

    fun openTermDetail(term: StockTerm) {
        _uiState.update { it.copy(selectedTerm = term) }
    }

    fun closeTermDetail() {
        _uiState.update { it.copy(selectedTerm = null) }
    }

    fun toggleTermBookmark(termId: String) {
        _uiState.update { state ->
            val updated = if (termId in state.bookmarkedTermIds) {
                state.bookmarkedTermIds - termId
            } else {
                state.bookmarkedTermIds + termId
            }
            state.copy(bookmarkedTermIds = updated)
        }
        viewModelScope.launch { prefsRepo.toggleTermBookmark(termId) }
    }

    fun openLearning() {
        _uiState.update { it.copy(isLearningOpen = true) }
    }

    fun closeLearning() {
        _uiState.update { it.copy(isLearningOpen = false, activeLesson = null, activeQuizModule = null) }
    }

    fun toggleExpandedModule(moduleId: String) {
        _uiState.update {
            it.copy(expandedModuleId = if (it.expandedModuleId == moduleId) null else moduleId)
        }
    }

    fun openLesson(lesson: CourseLesson) {
        _uiState.update {
            it.copy(
                isLearningOpen = true,
                activeLesson = lesson,
                activeQuizModule = null,
                expandedModuleId = lesson.moduleId
            )
        }
    }

    fun closeLesson() {
        _uiState.update { it.copy(activeLesson = null) }
    }

    fun openModuleQuiz(module: CourseModule) {
        _uiState.update {
            it.copy(
                isLearningOpen = true,
                activeQuizModule = module,
                activeLesson = null
            )
        }
    }

    fun closeModuleQuiz() {
        _uiState.update { it.copy(activeQuizModule = null) }
    }

    fun toggleLessonCompleted(lessonId: String) {
        val nowCompleted = lessonId !in _uiState.value.completedLessonIds
        _uiState.update { state ->
            val updated = if (nowCompleted) {
                state.completedLessonIds + lessonId
            } else {
                state.completedLessonIds - lessonId
            }
            state.copy(completedLessonIds = updated)
        }
        viewModelScope.launch { prefsRepo.setLessonCompleted(lessonId, nowCompleted) }
    }

    fun markLessonCompleted(lessonId: String) {
        if (lessonId in _uiState.value.completedLessonIds) return
        _uiState.update { it.copy(completedLessonIds = it.completedLessonIds + lessonId) }
        viewModelScope.launch { prefsRepo.setLessonCompleted(lessonId, true) }
    }

    fun markQuizPassed(moduleId: String) {
        _uiState.update { it.copy(passedQuizModuleIds = it.passedQuizModuleIds + moduleId) }
        viewModelScope.launch { prefsRepo.markQuizPassed(moduleId) }
    }

    fun resetLearningProgress() {
        _uiState.update {
            it.copy(completedLessonIds = emptySet(), passedQuizModuleIds = emptySet())
        }
        viewModelScope.launch { prefsRepo.resetLearningProgress() }
    }

    fun selectChecklistCategory(category: ChecklistCategory) {
        _uiState.update { it.copy(selectedChecklistCategory = category) }
    }

    fun toggleChecklistItem(itemId: String) {
        _uiState.update { state ->
            val updated = if (itemId in state.checkedChecklistIds) {
                state.checkedChecklistIds - itemId
            } else {
                state.checkedChecklistIds + itemId
            }
            state.copy(checkedChecklistIds = updated)
        }
        viewModelScope.launch { prefsRepo.toggleChecklistItem(itemId) }
    }

    fun resetCurrentChecklist() {
        val category = _uiState.value.selectedChecklistCategory
        val idsToClear = TradingPlaybookData.checklistItems
            .filter { it.category == category }
            .map { it.id }
            .toSet()
        _uiState.update { it.copy(checkedChecklistIds = it.checkedChecklistIds - idsToClear) }
        viewModelScope.launch { prefsRepo.resetChecklistForIds(idsToClear) }
    }

    fun setEmotionState(emotion: EmotionState) {
        _uiState.update { it.copy(emotionState = emotion) }
        viewModelScope.launch { prefsRepo.setEmotionStatus(emotion.key) }
    }

    fun setCurrency(currency: String) {
        _uiState.update { state ->
            if (state.currency == currency) return@update state
            if (currency == "USD") {
                state.copy(
                    currency = "USD",
                    capitalInput = "1000",
                    entryPriceInput = "100",
                    stopLossPriceInput = "95",
                    takeProfitPriceInput = "112",
                    useIdxLot = false
                )
            } else {
                state.copy(
                    currency = "IDR",
                    capitalInput = "10000000",
                    entryPriceInput = "2000",
                    stopLossPriceInput = "1900",
                    takeProfitPriceInput = "2250",
                    useIdxLot = true
                )
            }
        }
        viewModelScope.launch { prefsRepo.setCurrency(currency) }
    }

    fun updateCapitalInput(value: String) {
        _uiState.update { it.copy(capitalInput = sanitizeNumberInput(value)) }
    }

    fun updateRiskPercent(percent: Float) {
        _uiState.update { it.copy(riskPercent = percent.coerceIn(0.25f, 5f)) }
    }

    fun applyRiskPreset(percent: Float) {
        _uiState.update { it.copy(riskPercent = percent) }
    }

    fun updateEntryPrice(value: String) {
        _uiState.update { it.copy(entryPriceInput = sanitizeNumberInput(value)) }
    }

    fun updateStopLossPrice(value: String) {
        _uiState.update { it.copy(stopLossPriceInput = sanitizeNumberInput(value)) }
    }

    fun updateTakeProfitPrice(value: String) {
        _uiState.update { it.copy(takeProfitPriceInput = sanitizeNumberInput(value)) }
    }

    fun toggleUseIdxLot(useLot: Boolean) {
        _uiState.update { it.copy(useIdxLot = useLot) }
    }

    fun updateSimWinRate(rate: Float) {
        _uiState.update { it.copy(simWinRate = rate.coerceIn(20f, 80f)) }
    }

    fun updateSimRewardRatio(ratio: Float) {
        _uiState.update { it.copy(simRewardRatio = ratio.coerceIn(1f, 5f)) }
    }

    fun updateDrawdownPercent(percent: Float) {
        _uiState.update { it.copy(drawdownPercent = percent.coerceIn(5f, 90f)) }
    }

    private fun sanitizeNumberInput(raw: String): String {
        val cleaned = raw.filter { it.isDigit() || it == '.' }
        val dotIndex = cleaned.indexOf('.')
        return if (dotIndex == -1) cleaned
        else cleaned.substring(0, dotIndex + 1) + cleaned.substring(dotIndex + 1).replace(".", "")
    }
}
