package com.example.ajarprompt // Pastikan ini sesuai nama paket Anda

// Model untuk Statistik Dashboard
data class AppStats(
    val total_prompt: Long = 0,
    val total_web: Long = 0,
    val last_updated: String = ""
)

// Model untuk Item Prompt
data class PromptItem(
    val title_id: String = "",
    val title_en: String = "",
    val content_id: String = "",
    val content_en: String = "",
    val category: String = "",
    val target_level: String = ""
)