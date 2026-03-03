fun main() {
    val text = "Hello Kotlin"
    var count = 0
    for (c in text.lowercase()) {
        if (c in "aeiou") count++
    }
    println(count)
}