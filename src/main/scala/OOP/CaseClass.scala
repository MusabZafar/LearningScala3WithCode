package OOP

/**
 * A case class in Scala is a special type of class designed for:
 * - Immutable data modeling
 * - Pattern matching
 * - Concise syntax
 * It is commonly used in functional programming and ADTs (Algebraic Data Types).
 */

// Define a simple case class
case class Person3(name: String, age: Int)

object CaseClassFeatures extends App {

	// 1. apply() - Automatically available; no need for `new`
	val p1 = Person3("Alice", 25)
	println(s"Created using apply(): $p1") // Person3(Alice,25)

	// 2. toString() - Auto-generated readable output
	println(s"String representation: $p1.toString => $p1")

	// 3. equals() - Structural equality based on fields
	val p2 = Person3("Alice", 25)
	println(s"Equals check: p1 == p2 => ${p1 == p2}") // true

	// 4. hashCode() - Consistent with equals()
	println(s"Hash codes: p1.hashCode = ${p1.hashCode}, p2.hashCode = ${p2.hashCode}")

	// 5. copy() - Clone with modified fields
	val p3 = p1.copy(age = 26)
	println(s"Copied with updated age: $p3") // Person3(Alice,26)

	// 6. Pattern Matching - Matching based on fields
	def describe(person: Person3): String = person match {
		case Person3("Alice", 25) => "Alice is 25 years old."
		case Person3(name, age)   => s"$name is $age years old."
	}

	println("Pattern match result: " + describe(p1)) // Alice is 25 years old.
	println("Pattern match result: " + describe(p3)) // Alice is 26 years old.

	// 7. Destructuring - Tuple-style extraction
	val Person3(name, age) = p1
	println(s"Destructured: name = $name, age = $age")

	// 8. componentN() and productElement - Positional access
	println(s"component1: ${p1.productElement(0)}") // Alice
	println(s"component2: ${p1.productElement(1)}") // 25

	// Alternative using productIterator
	println(s"Using productIterator: ${p1.productIterator.toList.mkString(", ")}")
	println(s"Using productArity: ${p1.productArity}") // Number of fields

	// 9. Serializable - All case classes are serializable
	println(s"Is serializable: ${p1.isInstanceOf[Serializable]}") // true

	// 10. Product trait support
	println(s"Product prefix (class name): ${p1.productPrefix}")  // Person3
	println(s"Product iterator: ${p1.productIterator.mkString(", ")}") // Alice, 25
}
