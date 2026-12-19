package arsir.dev.lab.kotlin.compiler

data class TokenSpecimen(
    val id: Int,
    val raw: String,
)

fun greet(name: String, prefix: String = "Hello"): String {
    return "$prefix, $name!"
}

fun measureIfString(input: Any): Int {
    return if (input is String) {
        input.length
    } else {
        -1
    }
}