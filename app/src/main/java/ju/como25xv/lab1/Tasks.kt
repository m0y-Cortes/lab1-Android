package ju.como25xv.lab1

data class Tasks(
    var id: Int,
    var title: String,
    var description: String
)

fun getFakeTasks() : List<Tasks>{
    return listOf<Tasks>(
        Tasks(1, "Grocery shop", "Lorem Ipsume -----------"),
        Tasks(2, "Gym", "Lorem Ipsume -----------"),
        Tasks(3, "Pay bills", "Lorem Ipsume -----------")
    )
}