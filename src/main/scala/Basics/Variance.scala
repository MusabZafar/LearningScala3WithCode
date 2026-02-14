package Basics

object VariancePositions {
	class Animal

	class Dog extends Animal

	class Cat extends Animal

	class Crocodile extends Animal
//The +T means MyList is covariant in type T. its a producer
	class MyList[+T]

	/**
	 * ✅ Covariance Rule:
	 * If Dog is a subtype of Animal, then:
	 * ✔ MyList[Dog] is a subtype of MyList[Animal].
	 *
	 * Produce values of type T
	 * Example: You can safely read an Animal from a MyList[Dog] if treated as MyList[Animal]
	 * You cannot add arbitrary Animals to MyList[Dog] — this maintains type safety.
	 *
	 * What Happens if No +T?
	 * MyList[Dog] and MyList[Animal] are unrelated.
	 * You cannot assign new MyList[Dog] to a MyList[Animal] reference.
	 * This is called invariance, the default in Scala.
	 */

	// if Dogs are Animals, then is a MyList[Dog] also a MyList[Animal]
	// the variance question

	// 1 - yes => generic type is COVARIANT = retrieves or produce T
	val aAnimal: Animal = new Dog
	val animals: MyList[Animal] = new MyList[Dog]
	// 2 - no => generic type is INVARIANT

	// 3 - hell-no! backwards => generic type is CONTRAVARIANT = acts on, or consumes T 
	class Vet[-T]
	val lassiesVet: Vet[Dog] = new Vet [Animal]

	class MyStream[T] {
		infix def -->:(value: T): MyStream[T] = {
			println(s"Adding $value to stream")
			this
		}
	}

	val myStream = 1 -->: 2 -->: 3 -->: new MyStream[Int]

}