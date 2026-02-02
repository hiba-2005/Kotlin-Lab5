fun factorialTrace(number: Int): Int {
    println("Appel de factorialTrace($number)")

    if (number <= 1) {
        println("Base case atteint pour $number, retour 1")
        return 1
    }

    val result = factorialTrace(number - 1) * number
    println("Retour de factorialTrace($number) = $result")
    return result
}
fun main() {
    println("=== Trace récursive ===")
    val r = factorialTrace(5)
    println("Résultat final = $r")
}