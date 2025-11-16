package ju.como25xv.lab1

object Routes {
    var ListScreen = "list_screen"
    var TaskScreen = "task_screen/{task}"
    fun taskScreenRoute(task: String) = "task_screen/$task"

    var EditScreen = "edit_screen"
}