package ju.como25xv.lab0.data

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.collections.emptyList


class TodoViewModel : ViewModel() {
    private val _todos = MutableStateFlow<List<Todo>>(emptyList())
    val todos: StateFlow<List<Todo>> = _todos.asStateFlow()

    private var nextId = 1

    fun addTodo(title: String, content: String) {
        val newTodo = Todo(
            id = nextId++,
            title = title,
            content = content
        )
        _todos.value = _todos.value + newTodo
    }

    fun getTodoById(id: Int): Todo? {
        return _todos.value.find { it.id == id }
    }

    fun updateTodo(id: Int, title: String, content: String) {
        _todos.value = _todos.value.map { todo ->
            if (todo.id == id) {
                todo.copy(title = title, content = content)
            } else {
                todo
            }
        }
    }

    fun deleteTodo(id: Int) {
        _todos.value = _todos.value.filter { it.id != id }
    }
}