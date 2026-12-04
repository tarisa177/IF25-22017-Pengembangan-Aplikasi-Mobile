
package com.itera.pam.p4.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

// Latihan 3: Todo App dengan ViewModel — implementasi MVVM pattern (slide P4 hal. 31)
//
// Checklist:
// [x] Data class Todo
// [x] TodoUiState dengan list
// [x] TodoViewModel dengan StateFlow
// [x] Add todo function
// [x] Toggle done function
// [x] TextField untuk input
// [x] LazyColumn untuk list
// [x] Checkbox untuk done

// 1. Data class
data class Todo(val id: Int, val text: String, val done: Boolean)

data class TodoUiState(
    val todos: List<Todo> = emptyList(),
    val input: String = ""
)

// 2. ViewModel
class TodoViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(TodoUiState())
    val uiState: StateFlow<TodoUiState> = _uiState.asStateFlow()

    fun onInputChange(text: String) {
        _uiState.value = _uiState.value.copy(input = text)
    }

    fun addTodo() {
        val currentInput = _uiState.value.input.trim()
        if (currentInput.isNotBlank()) {
            val newTodos = _uiState.value.todos + Todo(
                id = _uiState.value.todos.size + 1,
                text = currentInput,
                done = false
            )
            _uiState.value = _uiState.value.copy(todos = newTodos, input = "")
        }
    }

    fun toggleTodo(id: Int) {
        val newTodos = _uiState.value.todos.map { todo ->
            if (todo.id == id) todo.copy(done = !todo.done) else todo
        }
        _uiState.value = _uiState.value.copy(todos = newTodos)
    }
}

// 3. Compose UI
@Composable
fun Handson3Screen(viewModel: TodoViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsState()

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Latihan 3: Todo App dengan ViewModel")

        OutlinedTextField(
            value = uiState.input,
            onValueChange = { viewModel.onInputChange(it) },
            label = { Text("Task description") },
            modifier = Modifier.padding(vertical = 8.dp)
        )

        Button(
            onClick = { viewModel.addTodo() },
            modifier = Modifier.padding(bottom = 8.dp)
        ) {
            Text("Tambah")
        }

        LazyColumn(modifier = Modifier.padding(top = 8.dp)) {
            items(uiState.todos, key = { it.id }) { todo ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(vertical = 4.dp)
                ) {
                    Checkbox(
                        checked = todo.done,
                        onCheckedChange = { viewModel.toggleTodo(todo.id) }
                    )
                    Text(
                        text = todo.text,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }
        }
    }
}
