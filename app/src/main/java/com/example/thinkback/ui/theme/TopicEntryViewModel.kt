package com.example.thinkback.ui.theme

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import java.time.LocalDate

data class TopicUiState(
    val title: String = "",
    val courseLink: String = "",
    val notes: String = "",
    val subject: String = "",
    val difficulty: Difficulty = Difficulty.Medium,
    val isTitleValid: Boolean = true
)

class TopicEntryViewModel(private val topicDao: TopicDao) : ViewModel() {

    var uiState by mutableStateOf(TopicUiState())
        private set

    fun onTitleChange(newTitle: String) {
        uiState = uiState.copy(title = newTitle, isTitleValid = newTitle.isNotBlank())
    }

    fun onCourseLinkChange(link: String) { uiState = uiState.copy(courseLink = link) }
    fun onNotesChange(notes: String) { uiState = uiState.copy(notes = notes) }
    fun onSubjectChange(subject: String) { uiState = uiState.copy(subject = subject) }
    fun onDifficultyChange(diff: Difficulty) { uiState = uiState.copy(difficulty = diff) }

    // Inside TopicEntryViewModel.kt
    private val scheduler = SpacedRepetitionScheduler()

    fun saveTopic(onSuccess: () -> Unit) {
        if (uiState.title.isBlank()) return

        viewModelScope.launch {
            val today = LocalDate.now()

            // Generate the schedule using the use-case
            val schedule = scheduler.getRevisionDates(today, uiState.difficulty)

            val topicEntity = TopicEntity(
                title = uiState.title,
                subject = uiState.subject,
                difficulty = uiState.difficulty.name,
                dateLearned = today.toEpochDay(),
                revisionDates = schedule.map { it.toEpochDay() }
            )

            topicDao.insertTopic(topicEntity)
            onSuccess()
        }
    }
}
