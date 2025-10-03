fun main() {
    print("Ingresa un número para factorizar: ")
    val numero = readLine()?.toIntOrNull()

    if (numero == null || numero <= 1) {
        println("Ingresa un número entero mayor a 1.")
        return
    }

    var n = numero
    val factores = mutableListOf<Int>()

    var divisor = 2
    while (n > 1) {
        while (n % divisor == 0) {
            factores.add(divisor)
            n /= divisor
        }
        divisor++
    }

    println("Factorización prima de $numero:")
    println(factores.joinToString(" × "))
}
