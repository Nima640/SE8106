fun main() {
    val numbers = listOf(-2, 5, 3, -1, 4)
    var sum = 0
    for (n in numbers) {
        if (n > 0) sum += n
    }
    println(sum)
}