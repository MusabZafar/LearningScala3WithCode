package OOP

import scala.language.postfixOps

object MethodNotation extends App {

	// Define a Person class with method notations
	class Person(val name: String, favouriteMovie: String) {

		// Standard method: checks if the given movie is the person's favourite
		def likes(movie: String): Boolean = movie == favouriteMovie

		// Infix method: returns a string showing two people hanging out
		def hangoutWith(person: Person): String = s"${this.name} is hanging out with ${person.name}"

		// Unary method: defines custom behavior for the unary '!' operator
		def unary_! : String = s"$name, what the heck?!"

		// Postfix method: no parameters, returns a Boolean
		def isAlive: Boolean = true

		// apply method: enables calling the object like a function
		def apply(): String = s"Hi, my name is $name and I like $favouriteMovie"

		// Overloading '+' operator to define custom behavior for Person + Person
		def +(person: Person): String = s"${this.name} is hanging out with ${person.name}"
	}

	// Creating an instance of Person
	val musab = new Person("musab", "house of cards")

	// Standard method call
	println(musab.likes("house of cards"))

	// Infix notation: works because likes is a method with a single parameter
	println(musab likes "house of cards")

	// Creating another Person instance
	val tom = new Person("tom", "fight club")

	// Infix notation with a custom method
	println(musab hangoutWith tom) // method call with syntactic sugar

	// Using overloaded '+' operator (also infix notation)
	println(musab + tom)

	// Demonstrating that operators are just method calls
	println(1 + 2) // normal addition
	println(1.+(2)) // method call equivalent to above

	// All operators in Scala are methods

	// Unary prefix notation: only works with -, +, ~, !
	val x = -1 // syntactic sugar for 1.unary_-
	val y = 1.unary_- // explicit method call

	// Custom unary operator '!' for Person
	println(!musab) // equivalent to musab.unary_!
	println(musab.unary_!)

	// Postfix notation: only allowed when you import scala.language.postfixOps
	println(musab.isAlive) // regular method call
	println(musab isAlive) // postfix notation (not recommended in general)

	// Apply method: allows object to be called like a function
	println(musab.apply()) // explicit call
	println(musab()) // using apply syntactic sugar
}