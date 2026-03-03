fun main() {
    val numbers = listOf(10, 5, 25, 8, 15)
    var max = numbers[0]
    for (n in numbers) {
        if (n > max) max = n
    }
    println(max)
}