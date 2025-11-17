package ju.como25xv.lab1

import androidx.compose.runtime.mutableStateListOf

class ToDoRepository {
    private val _todos = mutableStateListOf<ToDo>()
    val todos: List<ToDo> = _todos

    private var nextId = 1

    fun addToDo(title: String, content: String) {
        _todos.add(ToDo(nextId++, title, content))
    }

    fun updateToDo(id: Int, title: String, content: String) {
        val index = _todos.indexOfFirst { it.id == id }
        if (index != -1) {
            _todos[index] = ToDo(id, title, content)
        }
    }

    fun deleteToDo(id: Int) {
        _todos.removeIf { it.id == id }
    }

    fun getToDo(id: Int): ToDo? {
        return _todos.find { it.id == id }
    }
}