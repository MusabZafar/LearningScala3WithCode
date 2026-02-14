package OOP.Generics

import java.util

/**
 * Covariance is defined as sending a collection of subclass instance where a collection of a base class instance is
 * expected
*/
class Animal
class Dog extends Animal

	def printAnimals(animalList: util.ArrayList[Animal])={
		for(i <- 0 to animalList.size -1){
		println(animalList.get(i))
		}
	}
//
//val dogList= new util.ArrayList[Dog]
//println(dogList)
//def printAnimals[T<: Animal](animalList: util.ArrayList[Animal]) = {
//	for (i <- 0 to animalList.size - 1) {
//		println(animalList.get(i))
//	}
//}
object work extends App{
	val dogList = new util.ArrayList[Dog]
//	dogList.add(new Dog)
	println(dogList)
}