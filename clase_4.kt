// comentario basico
/*** comentario de funcion de multilinea 
 * ae_2026_02_jorge_saavedra_clase_4
 * ***/
/*comentario multilinea simple, Debilmente tipado, siempre tipar el codigo
 * */
 data class Student(
     val id: Long,
     val name: String,
     val email: String,
     val grade:Int,
     val isActive: Boolean
 )
fun main() {
    val student = Student(
        id = 1,
        name = "Ana",
        email="ana@gmail.com",
        grade = 8,
        isActive = false
    )
        val student2 = Student(
        id = 2,
        name = "Juan",
        email="juan@gmail.com",
        grade = 5,
        isActive = true
    )    

    val student3 = Student(
        id = 3,
        name = "Jorge",
        email="jorge@gmail.com",
        grade = 3,
        isActive = true
    )  

    println(student)
    if (student.isActive){
        println("El estudiante ${student.name} esta activo.")
    } else{
        println("El estudiante ${student.name} NO esta activo.")
    }
    val status: String = if(student.isActive){
        "Active"
    }else{
        "Inactivo"
    }
    println("El estudiante ${student.name} NO esta $status")

  
}