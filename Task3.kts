fun factorialIterative(number: Int): Int {
    var accumulator = 1

    for (i in 1..number) {
        accumulator = accumulator * i
    }

    return accumulator
}
fun factorialRecursive(number: Int): Int {
    if (number <= 1) {
        return 1
    }

    return factorialRecursive(number - 1) * number
}
fun main() {
    println("Lab récursion – Factorielle")

    println("=== Version itérative ===")
    println("factorialIterative(4) = " + factorialIterative(3))

    println("=== Version récursive ===")
    println("factorialRecursive(4) = " + factorialRecursive(3))
    println("factorialRecursive(5) = " + factorialRecursive(7))
}