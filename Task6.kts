

/* ========= Exercice 1 =========

*/
fun factorialRecursive(number: Int): Int {
    if (number <= 1) {
        return 1
    }
    return factorialRecursive(number - 1) * number
}

/* ========= Exercice 2 =========
   
*/
fun factorialSafe(number: Int): Int {
    if (number < 0) {
        println("Factorielle non définie pour les nombres négatifs: $number")
        return 0
    }
    if (number <= 1) {
        return 1
    }
    return factorialSafe(number - 1) * number
}

/* ========= Exercice 3 =========
   
*/
fun sumTo(n: Int): Int {
    if (n <= 1) {
        return n
    }
    return sumTo(n - 1) + n
}

/* ========= Exercice 4 =========
   
*/
fun power(base: Int, exponent: Int): Int {
    if (exponent == 0) {
        return 1
    }
    return base * power(base, exponent - 1)
}

/* ========= Tests ========= */
fun main() {

    println("=== Exercice 1 : Factorielle récursive ===")
    println("factorialRecursive(0) = ${factorialRecursive(0)}")
    println("factorialRecursive(1) = ${factorialRecursive(1)}")
    println("factorialRecursive(5) = ${factorialRecursive(6)}")

    println("\n=== Exercice 2 : Factorielle sécurisée ===")
    println("factorialSafe(-7) = ${factorialSafe(-7)}")
    println("factorialSafe(3) = ${factorialSafe(3)}")

    println("\n=== Exercice 3 : Somme récursive ===")
    println("sumTo(1) = ${sumTo(1)}")
    println("sumTo(6) = ${sumTo(6)}")
    println("sumTo(12) = ${sumTo(12)}")

    println("\n=== Exercice 4 : Puissance récursive ===")
    println("power(2, 0) = ${power(2, 0)}")
    println("power(2, 4) = ${power(2, 4)}")
    println("power(7, 4) = ${power(7, 4)}")
}
