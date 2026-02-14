package OOP

/**
 * Instructions for extending the Person class in Scala:
 *
 *   1. Overload the + operator
 *      Usage: mary + "the rockstar"
 *      Result: returns a new Person instance with the name "Mary (the rockstar)"
 *
 * 2. Add an 'age' field to the Person class
 *      - Implement a unary + operator
 *      - When used as +mary, it should return a new Person instance with age incremented by 1
 *
 * 3. Add a 'learns' method in the Person class
 *      - Usage: mary learns "Scala"
 *      - Result: returns a string like "Mary learns Scala"
 *      - Also add a learnsScala method that uses the learns method with "Scala"
 *      - Support postfix notation: e.g., mary learnsScala
 *
 * 4. Overload the apply method
 *      - Usage: mary(2)
 *      - Result: returns a string like "Mary watched Inception 2 times"
*/

/**
 * A class representing a person with name and age, extended with custom behaviors.
 *
 * Demonstrates:
 *   - Operator overloading (+)
 *   - Unary operator overloading (+person)
 *   - Method chaining (learns, learnsScala)
 *   - Postfix notation
 *   - Apply method overloading
 */
// PersonApp.scala

class Persons(val name: String, val age: Int = 0) {

	/**
	 * Overloads the + operator to return a new Person with an updated name.
	 *
	 * Usage:
	 * val updated = person + "the Rockstar"
	 * println(updated.name) // Mary (the Rockstar)
	 */
	def +(nickname: String): Persons = {
		new Persons(s"$name ($nickname)", this.age)
	}

	/**
	 * Overloads the unary + operator to increment the age by 1.
	 *
	 * Usage:
	 * val older = +person
	 * println(older.age) // if original was 30, now 31
	 */
	def unary_+ : Persons = {
		new Persons(this.name, this.age + 1)
	}

	/**
	 * Describes what the person is learning.
	 *
	 * Usage:
	 * println(person.learns("Scala")) // Mary learns Scala
	 */
	def learns(subject: String): String = s"$name learns $subject"

	/**
	 * A convenience method that returns the result of learns("Scala").
	 *
	 * Usage:
	 * println(person.learnsScala)
	 */
	def learnsScala: String = learns("Scala")

	/**
	 * Overloads the apply method to describe a viewing action.
	 *
	 * Usage:
	 * println(person(2)) // Mary watched Inception 2 times
	 */
	def apply(times: Int): String = s"$name watched Inception $times times"
}

object PersonApp extends App {
	val mary = new Persons("Mary", 30)

	// 1. Overload + operator
	val rockstarMary = mary + "the Rockstar"
	println(rockstarMary.name) // Mary (the Rockstar)

	// 2. Unary + operator to increment age
	val olderMary = +mary
	println(s"${olderMary.name} is now ${olderMary.age} years old") // Mary is now 31

	// 3. Learns method and Scala-specific version
	println(mary.learns("Scala")) // Mary learns Scala
	println(mary.learnsScala) // Mary learns Scala

	// 4. Apply method
	println(mary(2)) // Mary watched Inception 2 times
}

