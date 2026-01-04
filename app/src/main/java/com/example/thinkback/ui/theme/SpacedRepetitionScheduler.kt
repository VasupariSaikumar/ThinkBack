package com.example.thinkback.ui.theme

import java.time.LocalDate

class SpacedRepetitionScheduler {

    /**
     * Calculates revision dates based on the difficulty level.
     * @param startDate The date the topic was first learned.
     * @param difficulty The difficulty level (Easy, Medium, Hard).
     * @return A list of future LocalDates for revision.
     */
    fun getRevisionDates(startDate: LocalDate, difficulty: Difficulty): List<LocalDate> {
        val intervals = when (difficulty) {
            Difficulty.Easy -> listOf(1, 3, 7, 21, 60, 120)
            Difficulty.Medium -> listOf(1, 2, 5, 14, 45, 100)
            Difficulty.Hard -> listOf(1, 2, 4, 7, 14, 30, 90)
        }

        return intervals.map { daysToAdd ->
            startDate.plusDays(daysToAdd.toLong())
        }
    }
}