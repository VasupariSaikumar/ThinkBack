package com.example.thinkback.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopicEntryScreen(
    viewModel: TopicEntryViewModel,
    onBack: () -> Unit
) {
    val uiState = viewModel.uiState
    val subjects = listOf("Android", "Kotlin", "Machine Learning", "Data Structures")
    val difficulties = Difficulty.values()

    Scaffold(
        topBar = {
            LargeTopAppBar(title = { Text("New Topic", style = MaterialTheme.typography.headlineLarge) })
        },
        bottomBar = {
            Button(
                onClick = { viewModel.saveTopic(onSuccess = onBack) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
                    .height(56.dp),
                shape = MaterialTheme.shapes.medium
            ) {
                Text("Save Topic")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(horizontal = 24.dp)
                .verticalScroll(rememberScrollState())
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Title Field
            OutlinedTextField(
                value = uiState.title,
                onValueChange = viewModel::onTitleChange,
                label = { Text("Topic Title *") },
                isError = !uiState.isTitleValid,
                modifier = Modifier.fillMaxWidth(),
                supportingText = { if (!uiState.isTitleValid) Text("Title is required") }
            )

            // Subject Dropdown
            DropdownField(
                label = "Subject",
                options = subjects,
                selectedOption = uiState.subject,
                onOptionSelected = viewModel::onSubjectChange
            )

            // Difficulty Dropdown
            DropdownField(
                label = "Difficulty",
                options = difficulties.map { it.name },
                selectedOption = uiState.difficulty.name,
                onOptionSelected = { viewModel.onDifficultyChange(Difficulty.valueOf(it)) }
            )

            // Course Link
            OutlinedTextField(
                value = uiState.courseLink,
                onValueChange = viewModel::onCourseLinkChange,
                label = { Text("Course Link (Optional)") },
                modifier = Modifier.fillMaxWidth()
            )

            // Notes
            OutlinedTextField(
                value = uiState.notes,
                onValueChange = viewModel::onNotesChange,
                label = { Text("Notes (Optional)") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )

            Spacer(modifier = Modifier.height(100.dp)) // Padding for bottom button
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropdownField(
    label: String,
    options: List<String>,
    selectedOption: String,
    onOptionSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {
        OutlinedTextField(
            value = selectedOption,
            onValueChange = {},
            readOnly = true,
            label = { Text(label) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier.menuAnchor().fillMaxWidth()
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = {
                        onOptionSelected(option)
                        expanded = false
                    }
                )
            }
        }
    }
}