package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.tradingDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "disiplin_trade_prefs"
)

data class TradingUserPrefs(
    val darkTheme: Boolean = true,
    val bookmarkedTipIds: Set<String> = emptySet(),
    val bookmarkedTermIds: Set<String> = emptySet(),
    val completedLessonIds: Set<String> = emptySet(),
    val passedQuizModuleIds: Set<String> = emptySet(),
    val checkedChecklistIds: Set<String> = emptySet(),
    val emotionStatus: String = "CALM",
    val currency: String = "IDR"
)

class TradingPreferencesRepository(private val context: Context) {

    private object Keys {
        val DARK_THEME = booleanPreferencesKey("dark_theme")
        val BOOKMARKED_TIPS = stringSetPreferencesKey("bookmarked_tips")
        val BOOKMARKED_TERMS = stringSetPreferencesKey("bookmarked_terms")
        val COMPLETED_LESSONS = stringSetPreferencesKey("completed_lessons")
        val PASSED_QUIZ_MODULES = stringSetPreferencesKey("passed_quiz_modules")
        val CHECKED_CHECKLIST = stringSetPreferencesKey("checked_checklist")
        val EMOTION_STATUS = stringPreferencesKey("emotion_status")
        val CURRENCY = stringPreferencesKey("currency")
    }

    val prefsFlow: Flow<TradingUserPrefs> = context.tradingDataStore.data.map { prefs ->
        TradingUserPrefs(
            darkTheme = prefs[Keys.DARK_THEME] ?: true,
            bookmarkedTipIds = prefs[Keys.BOOKMARKED_TIPS] ?: emptySet(),
            bookmarkedTermIds = prefs[Keys.BOOKMARKED_TERMS] ?: emptySet(),
            completedLessonIds = prefs[Keys.COMPLETED_LESSONS] ?: emptySet(),
            passedQuizModuleIds = prefs[Keys.PASSED_QUIZ_MODULES] ?: emptySet(),
            checkedChecklistIds = prefs[Keys.CHECKED_CHECKLIST] ?: emptySet(),
            emotionStatus = prefs[Keys.EMOTION_STATUS] ?: "CALM",
            currency = prefs[Keys.CURRENCY] ?: "IDR"
        )
    }

    suspend fun setDarkTheme(enabled: Boolean) {
        context.tradingDataStore.edit { prefs ->
            prefs[Keys.DARK_THEME] = enabled
        }
    }

    suspend fun toggleBookmark(tipId: String) {
        context.tradingDataStore.edit { prefs ->
            val current = prefs[Keys.BOOKMARKED_TIPS] ?: emptySet()
            prefs[Keys.BOOKMARKED_TIPS] = if (tipId in current) current - tipId else current + tipId
        }
    }

    suspend fun toggleTermBookmark(termId: String) {
        context.tradingDataStore.edit { prefs ->
            val current = prefs[Keys.BOOKMARKED_TERMS] ?: emptySet()
            prefs[Keys.BOOKMARKED_TERMS] = if (termId in current) current - termId else current + termId
        }
    }

    suspend fun setLessonCompleted(lessonId: String, completed: Boolean) {
        context.tradingDataStore.edit { prefs ->
            val current = prefs[Keys.COMPLETED_LESSONS] ?: emptySet()
            prefs[Keys.COMPLETED_LESSONS] = if (completed) current + lessonId else current - lessonId
        }
    }

    suspend fun markQuizPassed(moduleId: String) {
        context.tradingDataStore.edit { prefs ->
            val current = prefs[Keys.PASSED_QUIZ_MODULES] ?: emptySet()
            prefs[Keys.PASSED_QUIZ_MODULES] = current + moduleId
        }
    }

    suspend fun resetLearningProgress() {
        context.tradingDataStore.edit { prefs ->
            prefs[Keys.COMPLETED_LESSONS] = emptySet()
            prefs[Keys.PASSED_QUIZ_MODULES] = emptySet()
        }
    }

    suspend fun toggleChecklistItem(itemId: String) {
        context.tradingDataStore.edit { prefs ->
            val current = prefs[Keys.CHECKED_CHECKLIST] ?: emptySet()
            prefs[Keys.CHECKED_CHECKLIST] = if (itemId in current) current - itemId else current + itemId
        }
    }

    suspend fun resetChecklistForIds(idsToClear: Set<String>) {
        context.tradingDataStore.edit { prefs ->
            val current = prefs[Keys.CHECKED_CHECKLIST] ?: emptySet()
            prefs[Keys.CHECKED_CHECKLIST] = current - idsToClear
        }
    }

    suspend fun setEmotionStatus(status: String) {
        context.tradingDataStore.edit { prefs ->
            prefs[Keys.EMOTION_STATUS] = status
        }
    }

    suspend fun setCurrency(currency: String) {
        context.tradingDataStore.edit { prefs ->
            prefs[Keys.CURRENCY] = currency
        }
    }
}
