package AdvancedScala3

/**
 * multi-word identifiers
 *
*/
object multiWordIdentifiers extends App {
	//Variables with Spaces
	val `total amount` = 100
	println(`total amount`)
	//Method Names with Spaces or Symbols
	def `print total`(x: Int) = println(s"The total is $x")
	`print total`(42)
	//Using Reserved Keywords as Identifiers
	//Scala also allows you to use reserved words as identifiers by enclosing them in backticks.
	val `class` = "Hello"
	println(`class`)

	/**
	 * ✅ When interacting with external systems like databases or APIs that have column names with spaces.
	 * ✅ When writing DSLs (Domain Specific Languages) in Scala, to make code more readable.
	 * ✅ When you need to use reserved keywords as variable names (although it's generally discouraged for clarity).
	 */
	// Interacting with External Systems (e.g., Database Columns with Spaces)
case class Payment(`total amount`: Double, date: String)

	val payment = Payment(250.0, "2025-06-30")

	println(s"Total amount is: ${payment.`total amount`}")

	//Writing DSLs (Domain Specific Languages) for Readability
			class Robot {
		def `move forward`(steps: Int): Unit = println(s"Moving forward $steps steps")

		def `turn left`(): Unit = println("Turning left")

		def `turn right`(): Unit = println("Turning right")
}

	val robot = new Robot
	robot.`move forward`(10)
	robot.`turn left`()
	robot.`move forward`(5)

	//Using Reserved Keywords as Identifiers
//	val `class` = "Economy"
	val `type` = "Ticket"

	println(s"Class: ${`class`}, Type: ${`type`}")


}

