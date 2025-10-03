fun main() {
    var intentos = 0
    val maxIntentos = 3

    while (intentos < maxIntentos) {
        print("Ingresa tu edad: ")
        val edad = readLine()?.toIntOrNull() ?: 0

        if (edad >= 18) {
            println(" Acceso permitido. Bienvenido.")
            return // Sale automáticamente del run
        } else {
            intentos++
            if (intentos < maxIntentos) {
                println(" No puedes acceder. Te quedan ${maxIntentos - intentos} intentos.")
            } else {
                println(" Acceso denegado. Has agotado tus intentos.")
                return // Sale automáticamente del run
            }
        }
    }
}
