package OOP

/**
 * 🔷 What is an object in Scala?
 * An object in Scala is a singleton instance of a class. It is created only once and provides:
        You do not create an object using new.
        It is created only once — there is exactly one instance in the JVM.
        It is used to hold methods, constants, or any logic that should not belong to a specific instance of a class.
 * A place to hold static-like members
 * A way to define utility methods
 * A way to write main methods for applications
 * A way to define companions to a class
*/

/**
 * Class representing a user in a banking system.
 * This class only defines instance-level (object-specific) behavior.
 */
//class User(val name: String, val age: Int) {
//	def greet(): String = s"Hi, I'm $name and I'm $age years old."
//}

/**
 * Companion object to the User class.
 *
 * Purpose:
 * - Acts as a **companion** to the User class (same name, same file).
 * - Provides **static-like factory methods**, like `apply`.
 * - Can access private members of the User class (if needed).
 */
//object User {
//	object User {

		/**
		 * Factory method to create a User without using the 'new' keyword.
		 *
		 * Purpose:
		 * - Makes object creation cleaner and more concise.
		 * - Lets you write `User("Ayaan", 25)` instead of `new User("Ayaan", 25)`.
		 * - This is Scala’s version of the static factory pattern in Java.
		 *
		 * Usage:
		 * val u = User("Ayaan", 25)  // automatically calls this apply method
		 */
		def apply(name: String, age: Int): User = new User(name, age)

		/**
		 * A utility method that returns a default user instance.
		 *
		 * Purpose:
		 * - Acts like a helper function to provide a pre-defined, generic user.
		 * - Useful when a real user is not available (e.g., Guest sessions).
		 *
		 * Usage:
		 * val guest = User.defaultUser()  // returns: new User("Guest", 0)
		 */
		def defaultUser(): User = new User("Guest", 0)
//	}


	/**
 * Utility object with static-like helper functions.
 *
 * Purpose:
 * - Demonstrates **holding static-like methods**.
 * - Replaces Java's `static` utility classes.
 */
object MathUtils {
	def square(x: Int): Int = x * x

	def isEven(n: Int): Boolean = n % 2 == 0
}

/**
 * Main application entry point.
 *
 * Purpose:
 * - Demonstrates using an `object` to define a **main method**.
 * - Required to run Scala apps — replaces Java’s `public static void main`.
 */
//object AppMain {
	def main(args: Array[String]): Unit = {

		println("=== Utility Methods (Static-like Members) ===")
		println(s"Square of 5: ${MathUtils.square(5)}") // 25
		println(s"Is 4 even? ${MathUtils.isEven(4)}") // true

		println("\n=== Creating Users with Companion Object ===")
		val u1 = User("Ayaan", 25) // calls User.apply() instead of new
		val u2 = User.defaultUser() // returns default user
		println(u1.greet()) // Hi, I'm Ayaan, and I'm 25 years old.
		println(u2.greet()) // Hi, I'm Guest, and I'm 0 years old.

		println("\n=== Running Main Application ===")
		println("Scala app executed via object with main method.")
	}
//}
