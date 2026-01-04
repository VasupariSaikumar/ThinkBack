package com.example.thinkback.ui.theme

import java.time.LocalDate

enum class Difficulty { Easy, Medium, Hard }

data class TopicModel(
    val id: Int = 0,
    val title: String,
    val courseLink: String? = null,
    val notes: String? = null,
    val subject: String,
    val difficulty: Difficulty = Difficulty.Medium,
    val dateLearned: LocalDate = LocalDate.now()
)