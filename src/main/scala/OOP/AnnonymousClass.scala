package OOP

/**
 * anonymous classes in Scala — a powerful but simple feature, especially useful when you want a quick one-time-use
 * implementation of a trait or abstract class without creating a separate named class.
 *
 * 🔹 What is an Anonymous Class?
 * An anonymous class is created inline, typically when:
 *
 * You want to implement a trait or abstract class temporarily
 *
 * You don’t need to reuse the implementation
 *
 * You want concise code without boilerplate
 *
 * SYNTAX
 * val instance = new TraitOrAbstractClass {
 * // override required members here
 * }
*/
abstract class TraitOrAbstractClass {

}
val instance = new TraitOrAbstractClass {
	// override required members here
}
/**
 * Real-World Example (Banking Notification System)
 * Let’s say you have a trait that sends messages to bank users:
 *
 * Instead of creating a named class like EmailNotifier or SMSNotifier, you can use an anonymous class:
*/

object AnonymousClassDemo extends App {

	/**
	 * Trait that defines the contract for sending notifications.
	 */
	trait Notifier {
		def send(user: String): Unit
	}

	/**
	 * Create an anonymous notifier for email.
	 */
	val emailNotifier = new Notifier {
		override def send(user: String): Unit =
			println(s"📧 Email sent to $user")
	}

	/**
	 * Create another anonymous notifier for SMS.
	 */
	val smsNotifier = new Notifier {
		override def send(user: String): Unit =
			println(s"📱 SMS sent to $user")
	}

	// Use the anonymous objects
	emailNotifier.send("Ali")
	smsNotifier.send("Ayaan")
}
/*
🧠 When to Use Anonymous Classes?
Use Case	Good Candidate?
Quick implementation of a trait	✅ Yes
One-time behavior override	✅ Yes
Full reusable logic for reuse	❌ Better to use a named class
Overriding abstract class methods	✅ Yes
*/
abstract class Transaction {
	def process(amount: Double): Unit
}

val payment = new Transaction {
	override def process(amount: Double): Unit =
		println(s"💳 Processed payment of $$${amount}")
}

//payment.process(99.99)
object AnonymousClasses extends App {

	abstract class Animal {
		def eat: Unit
	}

	// anonymous class
	val funnyAnimal: Animal = new Animal {
		override def eat: Unit = println("ahahahahahaah")
	}
	/*
		equivalent with

		class AnonymousClasses$$anon$1 extends Animal {
			override def eat: Unit = println("ahahahahahaah")
		}
		val funnyAnimal: Animal = new AnonymousClasses$$anon$1
	*/

	println(funnyAnimal.getClass)

	class Person(name: String) {
		def sayHi: Unit = println(s"Hi, my name is $name, how can I help?")
	}

	val jim = new Person("Jim") {
		override def sayHi: Unit = println(s"Hi, my name is Jim, how can I be of service?")
	}

	/*
		Exercises:
		1.  Generic trait MyPredicate[-T] with a little method test(T) => Boolean
		2.  Generic trait MyTransformer[-A, B] with a method transform(A) => B
		3.  MyList:
				- map(transformer) => MyList
				- filter(predicate) => MyList
				- flatMap(transformer from A to MyList[B]) => MyList[B]

				class EvenPredicate extends MyPredicate[Int]
				class StringToIntTransformer extends MyTransformer[String, Int]

				[1,2,3].map(n * 2) = [2,4,6]
				[1,2,3,4].filter(n % 2) = [2,4]
				[1,2,3].flatMap(n => [n, n+1]) => [1,2,2,3,3,4]
	*/
}
