package OOP

/**
 * Demonstrates abstract data types in Scala: abstract classes and traits.
 *
 * Highlights:
 * - How to use abstract classes for base "things"
 * - How to use traits to model reusable "behavior"
 * - Multiple trait inheritance
 */
object AbstractDataTypes extends App {

	/**
	 * Abstract class representing a generic Animal.
	 *
	 * Purpose:
	 * - Cannot be instantiated directly.
	 * - Defines abstract fields and methods that subclasses must implement.
	 */
	abstract class Animal {
		val creatureType: String     // abstract field
		def eat: Unit                // abstract method
	}

	/**
	 * Concrete class extending the abstract Animal class.
	 *
	 * Implements:
	 * - The `creatureType` field.
	 * - The `eat` method with cat-specific behavior.
	 */
	class Cat extends Animal {
		override val creatureType: String = "Mishi"

		override def eat: Unit = println("meow meow")
	}

	/**
	 * Trait representing carnivorous behavior.
	 *
	 * Purpose:
	 * - Traits are used to define reusable "behaviors".
	 * - Can be mixed into any class (even after inheritance).
	 */
	trait Carnivore {
		def eat(animal: Animal): Unit  // abstract method
	}

	/**
	 * Empty trait to demonstrate multiple trait mixing.
	 */
	trait ColdBloded

	/**
	 * Crocodile class demonstrates:
	 * - Inheriting from abstract class `Animal`
	 * - Mixing in multiple traits: `Carnivore`, `ColdBloded`
	 */
	class Crocodile extends Animal with Carnivore with ColdBloded {

		override val creatureType: String = "Croc"

		override def eat: Unit = println("momnomnom")

		/**
		 * Concrete implementation of Carnivore behavior.
		 */
		def eat(animal: Animal): Unit =
			println(s"I am a croc and I am eating ${animal.creatureType}")
	}

	/**
	 * Dummy Dog class to test polymorphism with `eat(animal: Animal)`
	 */
	class Dog extends Animal {
		override val creatureType: String = "Dog"
		override def eat: Unit = println("woof woof")
	}

	// Creating objects
	val dog = new Dog
	val croc = new Crocodile

	// Using trait method through polymorphism
	croc.eat(dog)

	/**
	 * Traits vs Abstract Classes in Scala
	 *
	 * - Traits do NOT take constructor parameters.
	 * - A class can inherit multiple traits, but only one abstract class.
	 * - Traits are ideal for modeling **behaviors** (like `Carnivore`)
	 * - Abstract classes are ideal for modeling **things/entities** (like `Animal`)
	 */
}
