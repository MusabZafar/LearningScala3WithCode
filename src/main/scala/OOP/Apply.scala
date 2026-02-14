package OOP

/**
 * 🧠 Why Overload apply?
 * Overloading apply allows you to create flexible, multiple ways to instantiate an object, using different sets of arguments — without writing new.
 * 
 * User Class with Overloaded apply Methods

*/

/**
 * A class representing a user with name and age.
 */
class User(val name: String, val age: Int) {
	def greet(): String = s"Hi, I'm $name and I'm $age years old."
}

/**
 * Companion object for the User class.
 *
 * Demonstrates overloading the apply method for flexible object creation.
 */
object User {

	/**
	 * Full-args factory method.
	 * Usage: User("Ayaan", 25)
	 */
	def apply(name: String, age: Int): User = new User(name, age)

	/**
	 * Partial-args factory method.
	 * Usage: User("Zara")
	 * Assumes default age = 0.
	 */
	def apply(name: String): User = new User(name, 0)

	/**
	 * Age-only factory method.
	 * Usage: User(18)
	 * Assigns a generic name = "Guest".
	 */
	def apply(age: Int): User = new User("Guest", age)

	/**
	 * Returns a default user (Guest, age 0).
	 */
	def defaultUser(): User = new User("Guest", 0)
}

object AppMain extends App {
	val u1 = User("Ayaan", 25) // full constructor
	val u2 = User("Zara") // only name, default age
	val u3 = User(18) // only age, name = Guest
	val u4 = User.defaultUser() // Guest, age 0

	println(u1.greet()) // Hi, I'm Ayaan, and I'm 25 years old.
	println(u2.greet()) // Hi, I'm Zara, and I'm 0 years old.
	println(u3.greet()) // Hi, I'm Guest, and I'm 18 years old.
	println(u4.greet()) // Hi, I'm Guest, and I'm 0 years old.
}
