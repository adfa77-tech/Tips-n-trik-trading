package com.example.model

enum class TradingCategory(val label: String, val shortLabel: String) {
    ALL("Semua", "Semua"),
    DAY_TRADING("Day Trading", "Day"),
    SWING_TRADING("Swing Trading", "Swing"),
    RISK_ANTI_BONCOS("Anti Boncos", "Risiko"),
    PSYCHOLOGY("Psikologi", "Mental"),
    SAVED("Tersimpan", "Simpan")
}

enum class ImpactLevel(val label: String) {
    KRUSIAL("Krusial"),
    TINGGI("Tinggi"),
    WAJIB("Wajib Disiplin")
}

data class TradingTip(
    val id: String,
    val title: String,
    val punchline: String,
    val category: TradingCategory,
    val impact: ImpactLevel,
    val readMinutes: Int,
    val whyItMatters: String,
    val actionSteps: List<String>,
    val realExample: String,
    val fatalMistake: String,
    val badgeMetric: String
)

data class GoldenRule(
    val number: String,
    val title: String,
    val subtitle: String,
    val metric: String,
    val linkedTipId: String
)

data class StyleComparisonRow(
    val aspect: String,
    val dayTrading: String,
    val swingTrading: String
)

enum class ChecklistCategory(val label: String) {
    DAY("Day Trading"),
    SWING("Swing Trading"),
    MENTAL("Cek Mental")
}

data class ChecklistItem(
    val id: String,
    val category: ChecklistCategory,
    val title: String,
    val detail: String,
    val isCritical: Boolean = false
)

enum class EmotionState(val key: String, val label: String, val subtitle: String) {
    CALM("CALM", "Tenang & Fokus", "Siap membaca data objektif tanpa terburu-buru"),
    FOMO("FOMO", "Terburu-buru / FOMO", "Takut ketinggalan harga? Tunggu pullback atau skip"),
    REVENGE("REVENGE", "Emosi / Balas Dendam", "Baru loss dan ingin langsung balik modal? STOP")
}

enum class GlossaryCategory(val label: String) {
    ALL("Semua"),
    BASICS("Dasar & Order"),
    FUNDAMENTAL("Fundamental"),
    TECHNICAL("Teknikal"),
    CORPORATE("Aksi Korporasi"),
    FLOW("Bandarmologi"),
    RISK_PSY("Risiko & Mental"),
    SAVED("Tersimpan")
}

data class StockTerm(
    val id: String,
    val term: String,
    val abbreviation: String,
    val category: GlossaryCategory,
    val shortDefinition: String,
    val detailedExplanation: String,
    val example: String,
    val proTip: String
)

enum class CourseLevel(val label: String) {
    BEGINNER("Pemula"),
    INTERMEDIATE("Menengah"),
    ADVANCED("Mahir")
}

data class LessonSection(
    val heading: String,
    val body: String
)

data class CourseLesson(
    val id: String,
    val moduleId: String,
    val code: String,
    val title: String,
    val summary: String,
    val readMinutes: Int,
    val sections: List<LessonSection>,
    val keyRuleLabel: String,
    val keyRuleContent: String,
    val caseStudy: String,
    val takeaway: String
)

data class QuizQuestion(
    val id: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class CourseModule(
    val id: String,
    val numberLabel: String,
    val title: String,
    val description: String,
    val level: CourseLevel,
    val estimatedMinutes: Int,
    val lessons: List<CourseLesson>,
    val quiz: List<QuizQuestion>
)

enum class AppTab(val label: String) {
    HOME("Beranda"),
    STRATEGIES("Strategi"),
    CALCULATOR("Kalkulator"),
    CHECKLIST("Checklist"),
    GLOSSARY("Kamus")
}
