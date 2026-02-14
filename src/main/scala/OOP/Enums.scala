package OOP

// EnumsDemo.scala
// Demonstrates all major Scala 3 enum features

// Simple Enum Example (like Java enums)
enum Color {
	case Red, Green, Blue
}

// Enum with constructor arguments and methods
enum Direction(val degrees: Int) {
	case North extends Direction(0)
	case East extends Direction(90)
	case South extends Direction(180)
	case West extends Direction(270)

	// Method in enum body
	def isVertical: Boolean = this == North || this == South
}

// Enum with fields, methods, and pattern matching
enum Weekday(val isWeekend: Boolean) {
	case Monday extends Weekday(false)
	case Tuesday extends Weekday(false)
	case Wednesday extends Weekday(false)
	case Thursday extends Weekday(false)
	case Friday extends Weekday(false)
	case Saturday extends Weekday(true)
	case Sunday extends Weekday(true)

	def describe: String =
		if isWeekend then s"$this is a weekend"
		else s"$this is a weekday"
}

// ADT-style enum (Algebraic Data Type) with different cases
enum Shape1 {
	case Circle(radius: Double)
	case Rectangle(width: Double, height: Double)
	case Square(side: Double)

	// Abstract method (each case must implement it)
	def area: Double = this match {
		case Circle(r) => Math.PI * r * r
		case Rectangle(w, h) => w * h
		case Square(s) => s * s
	}
}

// Enum with method override based on cases
enum Animal2 {
	case Dog, Cat, Cow

	def sound: String = this match {
		case Dog => "Woof"
		case Cat => "Meow"
		case Cow => "Moo"
	}
}

// Enum with HTTP-like status codes
enum Status(val code: Int) {
	case Ok extends Status(200)
	case NotFound extends Status(404)
	case Forbidden extends Status(403)

	def isError: Boolean = code >= 400

	def describe: String = this match {
		case Ok => "Everything is OK."
		case NotFound => "Resource was not found."
		case Forbidden => "Access is forbidden."
	}
}

// Main method to test all enums
@main def testEnums(): Unit = {
	println("=== Simple Enum ===")
	val c: Color = Color.Green
	println(s"Color: $c")
	println("All Colors: " + Color.values.mkString(", "))

	println("\n=== Direction Enum ===")
	val d = Direction.North
	println(s"${d} is vertical: ${d.isVertical}")
	println("Degrees of West: " + Direction.West.degrees)

	println("\n=== Weekday Enum ===")
	Weekday.values.foreach(day => println(day.describe))

	println("\n=== Shape Enum ===")
	val s1 = Shape1.Circle(2.5)
	val s2 = Shape1.Rectangle(2.0, 3.0)
	val s3 = Shape1.Square(4.0)
	println(s"Circle area: ${s1.area}")
	println(s"Rectangle area: ${s2.area}")
	println(s"Square area: ${s3.area}")

	println("\n=== Animal Enum ===")
	Animal2.values.foreach(a => println(s"${a}: ${a.sound}"))

	println("\n=== Status Enum ===")
	val status = Status.Forbidden
	println(s"Status Code: ${status.code}")
	println(s"Is error? ${status.isError}")
	println(status.describe)

	println("All Status values:")
	Status.values.foreach(s => println(s"$s = ${s.code}"))
}
