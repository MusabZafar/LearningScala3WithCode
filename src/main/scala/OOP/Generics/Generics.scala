package OOP.Generics

object Generics extends App{
	class MyList[A] {

	}
	class MyMap[key,value]
	val listOfInteger=new MyList[Int]
	val listOfStrings=new MyList[String]

	//generics methods
	object MyList {
		def empty[A]:MyList[A] = ???
	}
	val emptyListOfInteger = MyList.empty[Int]

	//Vairanace Problem
	class Animal
	class Cat extends Animal
	class Dog extends Animal
	// List[Cat] extends List[Animal] = Covariance
	class CovariantList[+A]
	val animal: Animal = new Cat
	val animalList:CovariantList[Animal] = new CovariantList[Cat]
	// animalList.add(new Dog) ??? Hard Question => we return a list of Animal

	// No = Invariance
	class InvarianList[A]
	val invariantAnimalList:InvarianList[Animal] =new InvarianList[Animal]

	// Hell, no! Contravariance
	class Trainer[-A]
	val trainer:Trainer[Cat] = new Trainer[Animal]

	// bounded types
	class Cage [A <: Animal ](animal:A)
	val cage=new Cage(new Dog)

	class Car
//	val newCage=new Cage(new Car)

}