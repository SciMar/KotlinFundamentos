import java.util.Scanner

fun main() {
    /*
    var edad: Int = 33
    var edadDos: Int = edad + 1
    println("Tu edad mas uno, es: $edadDos")

    val nombre: String = "Marcela"
    val ciudad: String = "Bogotá"
    println("Hola $nombre, tú vives en $ciudad")

    val numeroEntero: Int = 56
    val numeroDouble: Double = 3.6
    val booleano: Boolean = false
    val cadenaTxt: String = "Pepito"
    println(
        "Numero Entero: $numeroEntero, Numero Double: $numeroDouble, " +
                "Numero Booleano: $booleano, String: $cadenaTxt"
    )

    var altura: Float = 1.53f
    println("Tu altura es: $altura")

    val entrada = Scanner(System.`in`)

    print("Introduce un número: ")
    val numUno = entrada.nextFloat()

    print("Introduce otro número: ")
    val numDos = entrada.nextFloat()

    val suma = numUno + numDos
    val resta = numUno - numDos
    val mult = numUno * numDos
    val divi = numUno / numDos
    val modulo = numUno % numDos

    println("La suma de esos dos números es: $numUno+$numDos= $suma")
    println("La resta de esos dos números es: $numUno-$numDos= $resta")
    println("La multiplicación de esos dos números es: $numUno*$numDos= $mult")
    println("La división de esos dos números es: $numUno/$numDos= $divi")
    println("El módulo de esos dos números es: $numUno%$numDos = $modulo")
    */

    /*val entradaUno = Scanner(System.`in`)

        print("Ingrese su edad: ")
        val edadUno = entradaUno.nextFloat()

        print("Ingrese edad de la otra persona: ")
        val edadTres = entradaUno.nextFloat()

        if (edadUno > edadTres) {
            println("Usted es el mayor")
        } else if (edadUno < edadTres){
            println("Usted es el menor")
        } else {
            println("Ambos tienen la misma edad")
        } */
    /*val hablaIngles: Boolean = true
    val hablaEspanol: Boolean = true

    val Bilingue = hablaIngles && hablaEspanol
    println("Bilingue: $Bilingue")

    val NoBilingue = hablaIngles || hablaEspanol
    println("No Bilingue: $NoBilingue")

    val soloIngles = !hablaEspanol
    println("Solo Ingles: $soloIngles")0
     */
    /*var numeroUno: Int = 5
    println("Numero uno entero: $numeroUno")

    var numeroDouble = numeroUno.toDouble()
    println("Numero uno a double: $numeroDouble")

    var numeroString = numeroUno.toString()
    println("Numero uno a string: $numeroString")



    val scanner = Scanner(System.`in`)
    print("Ingrese un número decimal: ")
    val numDecimal = scanner.nextDouble()
    println("Su número decimal es: $numDecimal ")

    var numEntero = numDecimal.toInt()
    println("Su número entero es: $numEntero ")



    //calculo de un triángulo equilatero

   val scanner = Scanner(System.`in`)

    //solicitar al usuario la base y la altura del triángulo
    print("Ingrese la base del triángulo: ")
    val base = scanner.nextDouble()

    print("Ingrese la altura del triángulo: ")
    val altura = scanner.nextDouble()

    //calcular el área del triángulo
    val area = (base * altura) / 2

    println("El área del triángulo es: $area") */

    val scanner = Scanner(System.`in`)

    print("Ingrese su edad: ")
    val edad = scanner.nextInt()

    if (edad >= 18 && edad <= 59) {
        println("Usted es adulto")
    } else if (edad >= 60) {
        println("Usted es adulto mayor")
    } else
        println("Usted es menor de edad")
}