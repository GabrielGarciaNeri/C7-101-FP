package com.example.c7_101_fp

//classes and objects
class student(
    val name: String,
    val age: Int,
    val isActive: Boolean

)

//classes with functions
class User(
    val username: String,
    val verified: Boolean
){
    fun showProfile(){
        println("Username: $username")
        println("Verified: $verified")
    }
}
//challenge 4
class Book(
    val title: String,
    val author: String,
    val Year: Int
)

//Challenge 1
//Function to calculate discount

fun main(){
    val originalPrice = 50.0
    val discountPercentage = 10.0

    val finalPrice = calculateDiscount(originalPrice, discountPercentage)

    println("Original price $originalPrice")
    println("Discount: $discountPercentage")
    println("The final price $finalPrice")

    //Lambda Example 1
    val sayHi = {println("Hi!")}
    sayHi()


    //Lambda Example 2
    val greet = {name: String -> println("Hello $name")}
    greet("Ben")

    // Lambda Example 3 (returns a value)
    val multiply = {a: Int, b: Int -> a*b}
    println(multiply(6, 30))

    //Challenge 2
    val sayWelcome = {println("Welcome!")}
    sayWelcome()

    val city = {name: String -> println("My city is $name")}
    city("Imperial")

    val adding = {a: Int, b: Int -> a+b}
    println(adding(4, 36))

    val calculatedDiscount = {price: Double, discount: Double -> price*(discount/100)}
    println(calculatedDiscount(5.0,20.9))

    //Challenge 3
    val isEven = {number: Int -> number % 2 == 0 }  //modulus operator look up image in google

    val number1 = isEven(5)
    val number2 = isEven(12)
    println("Is 5 even? $number1")
    println("Is 6 even? $number2")

    //object 1
    val student1 = student(name = "Eduardo", age = 21, isActive = true)
    println(student1.name)
    println(student1.age)
    println(student1.isActive)

    //another object (user class)
    val user1 = User("dtona", verified = true)
    user1.showProfile()

    //Challenge 4
    val Book1 = Book(title = "Invincible", author = "Kirk", 2013)
    println(Book1.title)
    println(Book1.author)
    println(Book1.Year)


    //Nullability Examples

    var middleName: String? = null
    println(middleName)

    //Safe call operator
    var nickname1: String? = null


    //ELvis Operator
    val displayName = nickname1 ?: "No nickname"
    println(nickname1?.length)
    println(displayName)


    //challenge 5
    var lastName: String? = null
    println("last name: ${lastName ?: "Not provided"}")

    var GPA: Double? = null
    println("GPA: ${GPA ?: "No GPA available"}")


}

fun calculateDiscount(price: Double, discount: Double): Double{
    val discountAmount = price * (discount / 100)
    val finalPrice = price - discountAmount

    return finalPrice
}

