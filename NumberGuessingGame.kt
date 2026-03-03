fun main() {
    val correct = 7
    var guess = 0
    while (guess != correct) {
        print("Enter number: ")
        guess = readLine()!!.toInt()
    }
    println("Correct")
}