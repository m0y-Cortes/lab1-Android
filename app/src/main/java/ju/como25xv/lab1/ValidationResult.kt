package ju.como25xv.lab1

data class ValidationResult(
    val isValid: Boolean,
    val titleError: String? = null,
    val contentError: String? = null
)

fun validateToDo(title: String, content: String): ValidationResult {
    val titleError = when {
        title.length < 3 -> "Title must be at least 3 characters"
        title.length > 50 -> "Title must be at most 50 characters"
        else -> null
    }

    val contentError = when {
        content.length > 120 -> "Content must be at most 120 characters"
        else -> null
    }

    return ValidationResult(
        isValid = titleError == null && contentError == null,
        titleError = titleError,
        contentError = contentError
    )
}