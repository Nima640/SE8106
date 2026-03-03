fun main() {
    val numbers = listOf(1, 2, 2, 3, 4, 4, 5)
    val newList = mutableListOf<Int>()
    for (n in numbers) {
        if (!newList.contains(n)) newList.add(n)
    }
    println(newList)
}