package ju.como25xv.lab0.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ju.como25xv.lab0.data.TodoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UpdateScreen(
    todoId: Int,
    viewModel: TodoViewModel,
    onNavigateBack: () -> Unit
) {
    val todo = viewModel.getTodoById(todoId)

    var title by remember { mutableStateOf(todo?.title ?: "") }
    var content by remember { mutableStateOf(todo?.content ?: "") }
    var titleError by remember { mutableStateOf<String?>(null) }
    var contentError by remember { mutableStateOf<String?>(null) }

    if (todo == null) {
        LaunchedEffect(Unit) {
            onNavigateBack()
        }
        return
    }

    fun validate(): Boolean {
        var isValid = true

        titleError = when {
            title.isBlank() -> {
                isValid = false
                "Title cannot be empty"
            }
            title.length < 3 -> {
                isValid = false
                "Title must have at least 3 characters"
            }
            title.length > 50 -> {
                isValid = false
                "Title must have 50 characters or less"
            }
            else -> null
        }

        contentError = when {
            content.isBlank() -> {
                isValid = false
                "Content cannot be empty"
            }
            content.length > 120 -> {
                isValid = false
                "Content is too big, need to be less that 120 characters"
            }
            else -> null
        }

        return isValid
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Update this ToDo") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = title,
                onValueChange = {
                    title = it
                    titleError = null
                },
                label = { Text("Title") },
                isError = titleError != null,
                supportingText = titleError?.let { { Text(it) } },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = content,
                onValueChange = {
                    content = it
                    contentError = null
                },
                label = { Text("Content") },
                isError = contentError != null,
                supportingText = contentError?.let { { Text(it) } },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                maxLines = 8
            )

            Button(
                onClick = {
                    if (validate()) {
                        viewModel.updateTodo(todoId, title, content)
                        onNavigateBack()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Update ToDo")
            }
        }
    }
}