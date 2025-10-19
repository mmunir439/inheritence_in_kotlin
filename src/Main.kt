// Parent class (can be inherited because of `open`)
open class Student {

    // data members with default values
    var name: String = "Unknown"
    var age: Int = 0
    var gender: String = "Not specified"
    var semester: Int = 1

    // function to take input from user
    fun inputStudentDetails() {
        println("Enter your name:")
        name = readLine()!!

        println("Enter your age:")
        age = readLine()!!.toInt()

        println("Enter your gender:")
        gender = readLine()!!

        println("Enter your semester:")
        semester = readLine()!!.toInt()
    }

    // function to display student information
    fun outputStudentDetails() {
        println("Name: $name")
        println("Age: $age")
        println("Semester: $semester")
        println("Gender: $gender")
    }
}

// Child class (inherits Student class)
class CSStudent : Student() {

    // extra variable only for CS students
    var fyp: String = "Not decided yet"

    // function to input FYP info
    fun inputFYP() {
        println("Are you doing FYP?")
        fyp = readLine()!!
    }

    // function to display FYP info
    fun outputFYP() {
        println("FYP: $fyp")
    }
}

fun main() {
    // creating object of child class
    val s1 = CSStudent()

    // calling parent class function using child object
    s1.inputStudentDetails()

    // calling child class function
    s1.inputFYP()

    // printing details
    s1.outputStudentDetails()
    s1.outputFYP()
}
