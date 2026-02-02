fun factorialIterative(number: Int): Int {
    var accumulator = 1

    for (i in 1..number) {
        accumulator = accumulator * i
    }

    return accumulator
}
fun main() {
    println("Lab récursion – Factorielle")

    println("factorialIterative(1) = " + factorialIterative(1))  
    println("factorialIterative(4) = " + factorialIterative(3)) 
    println("factorialIterative(5) = " + factorialIterative(6))  
}