// comentario basico
/*** comentario de funcion de multilinea 
 * ae_2026_02_jorge_saavedra_clase_4
 * ***/
/*comentario multilinea simple, Debilmente tipado, siempre tipar el codigo
 * */
fun main() {
    val name: String = "Jhon"
    val lastName: String = "Salchichon"
    println("Hello $name $lastName" )
}
 data class Estudiante(
     val id: Long,
     val name: String,
     val email: String
 )