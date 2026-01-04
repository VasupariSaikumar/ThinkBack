package com.example.thinkback.ui.theme

import domain.models.Difficulty
import kotlinx.coroutines.delay

/**
 * Data class representing the analysis result from the AI.
 */
data class AnalysisResult(
    val title: String,
    val subject: String,
    val difficulty: Difficulty,
    val keywords: List<String>
)

class AIContentAnalyzer {

    /**
     * Simulates analyzing a link (Article, YouTube, or Course) using AI.
     * In a real implementation, this would perform a network call.
     */
    suspend fun analyzeContent(link: String): AnalysisResult {
        // Simulate network/processing latency
        delay(1500)

        // Mock Logic: Tailoring response based on keywords in the link
        return when {
            link.contains("kotlin", ignoreCase = true) || link.contains("android", ignoreCase = true) -> {
                AnalysisResult(
                    title = "Modern Android Development with Compose",
                    subject = "Android",
                    difficulty = Difficulty.Medium,
                    keywords = listOf("Jetpack Compose", "Kotlin", "MVVM", "State")
                )
            }
            link.contains("python", ignoreCase = true) || link.contains("machine", ignoreCase = true) -> {
                AnalysisResult(
                    title = "Introduction to Neural Networks",
                    subject = "Machine Learning",
                    difficulty = Difficulty.Hard,
                    keywords = listOf("Python", "Deep Learning", "Neurons", "Backpropagation")
                )
            }
            else -> {
                AnalysisResult(
                    title = "General Learning Resource",
                    subject = "General",
                    difficulty = Difficulty.Easy,
                    keywords = listOf("Education", "Study", "Notes")
                )
            }
        }
    }
}