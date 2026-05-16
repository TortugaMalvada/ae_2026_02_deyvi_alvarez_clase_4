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
    fun getStudentResult(student:Student):String{
        return when (student.grade){
        in 9..10 -> "Sobresaliente"
        in 7..8 -> "Aprobado"
        in 0..6 -> "Reprobado"
        else -> "Nota Invalida"
    }
    }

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

    val students = listOf(student, student2, student3)
    println(students)

    for (student in students){
        println ("${student.name} - ${student.grade}")       
    }
    
    for (variable in students){
        if(variable.isActive){
            println ("${variable.name} - ${variable.grade} - ${getStudentResult(variable)}")
        }  
    }
    val result = when (student.grade){
        in 9..10 -> "Sobresaliente"
        in 7..8 -> "Aprobado"
        in 0..6 -> "Reprobado"
        else -> "Nota Invalida"
    }

    println ("${student.name}: $result")
    
}