package com.example.model

enum class Language(val code: String, val displayName: String, val flag: String) {
    ENGLISH("en", "English", "🇺🇸"),
    JAPANESE("ja", "Japanese", "🇯🇵"),
    KOREAN("ko", "Korean", "🇰🇷"),
    CHINESE("zh", "Chinese", "🇨🇳"),
    VIETNAMESE("vi", "Vietnamese", "🇻🇳"),
    KHMER("km", "Khmer", "🇰🇭")
}

enum class Gender {
    MAN, WOMAN, BACKGROUND
}

data class TranscriptSegment(
    val id: String,
    val startTime: Float,
    val endTime: Float,
    val gender: Gender,
    val speakerName: String,
    val translations: Map<String, String>,
    val isSelected: Boolean = false
)

data class MediaFilePreset(
    val id: String,
    val fileName: String,
    val durationSeconds: Float,
    val fileSize: String,
    val format: String,
    val sampleRate: String,
    val bitRate: String,
    val segments: List<TranscriptSegment>
)
