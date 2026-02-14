package AdvancedScala3

import AdvancedScala3.AdvancedPatternMatching.Person

object AdvancedPatternMatching {

  /*
      PM:
        - Constants
        - Objects
        - Wildcards
        - variables
        - infix patterns
        - lists
        - case classes
     */

  // Define a simple class 'Person' with two fields: name and age
  class Person(val name: String, val age: Int)

  // Companion object for 'Person' - used for custom pattern matching (extractors)
  object Person {

    // First unapply method: Extractor for Person instances
    // Allows pattern matching on a Person object to extract name and age
    // Only succeeds if the person's age is 21 or older, otherwise the match fails
    def unapply(person: Person): Option[(String, Int)] =
      if (person.age < 21) None
      else Some((person.name, person.age))

    // Second unapply method: Extractor for an Int value (representing age)
    // Allows pattern matching directly on an Int to categorize age status
    def unapply(age: Int): Option[String] =
      if (age < 21) Some("minor")
      else Some("legally allowed to drink")
  }

  // Create a Person instance 'daniel' with name "Daniel" and age 102
  val daniel = new Person("Daniel", 102)

  // Pattern match on the 'daniel' object using the first unapply method
  // Since daniel's age is 102 (> 21), unapply returns Some(name, age), so the match succeeds
  val danielPM = daniel match {
    case Person(n, a) => s"Hi there, I'm $n" // n = "Daniel", a = 102
  }

  // Pattern match on daniel's age (an Int) using the second unapply method
  // Since daniel.age = 102 (> 21), unapply returns Some("legally allowed to drink"), match succeeds
  val danielLegalStatus = daniel.age match {
    case Person(status) => s"Daniel's legal drinking status is $status"
  }

  // ------------------- Custom Boolean Extractors ------------------------

  object even {
    // Custom extractor that matches if an Int is even
    def unapply(arg: Int): Boolean = arg % 2 == 0
  }

  object singleDigit {
    // Custom extractor that matches if an Int is between -9 and 9 (single digit)
    def unapply(arg: Int): Boolean = arg > -10 && arg < 10
  }

  val n: Int = 43

  // Pattern matching using custom Boolean extractors
  val mathProperty = n match {
    case even() => "an even number"
    case singleDigit() => "a one digit number"
    case _ => "no special property"
  }

  // ------------------- Infix Patterns ------------------------

  infix case class Or[A, B](a: A, b: B) // Infix case class for readable pattern matching

  val onEither = Or(2, "two")

  // Pattern matching using infix notation
  val humanDescriptionEither = onEither match {
    case number Or string => s"$number is written as $string"
  }

  // ------------------- Decomposing Lists ------------------------

  val aList = List(1, 2, 3)

  // Pattern matching on a List with the :: operator
  val listPM = aList match {
    case 1 :: rest => "a list starting with 1"
    case _ => "some uninteresting list"
  }

  // Pattern matching using varargs pattern for flexible matching
  val vararg = aList match {
    case List(1, _*) => "List starting with 1"
    case _ => "some other list"
  }

  // ------------------- Custom List Decomposition ------------------------

  abstract class MyList[A] {
    def head: A = throw new NoSuchElementException

    def tail: MyList[A] = throw new NoSuchElementException
  }

  case class Empty[A]() extends MyList[A]

  case class Cons[A](override val head: A, override val tail: MyList[A]) extends MyList[A]

  object MyList {
    // Custom unapplySeq allows pattern matching on MyList like a regular Scala List
    def unapplySeq[A](list: MyList[A]): Option[Seq[A]] =
      if (list == Empty()) Some(Seq.empty)
      else unapplySeq(list.tail).map(restOfSequence => list.head +: restOfSequence)
  }

  val myList: MyList[Int] = Cons(1, Cons(2, Cons(3, Empty())))

  val varargCustom = myList match {
    case MyList(1, _*) => "list starting with 1"
    case _ => "some other list"
  }

  // ------------------- Custom Return Type for unapply ------------------------

  abstract class Wrapper[T] {
    def isEmpty: Boolean

    def get: T
  }

  object PersonWrapper {
    // Custom extractor with Wrapper return type for advanced pattern matching
    def unapply(person: Person): Wrapper[String] = new Wrapper[String] {
      override def isEmpty = false

      override def get = person.name
    }
  }

  val weirdPersonPM = daniel match {
    case PersonWrapper(name) => s"Hey my name is $name"
  }

  // ------------------- Main Method ------------------------

  def main(args: Array[String]): Unit = {
    println(danielPM)
    println(danielLegalStatus)
    println(mathProperty)
    println(humanDescriptionEither)
    println(listPM)
    println(vararg)
    println(varargCustom)
    println(weirdPersonPM)
  }

}