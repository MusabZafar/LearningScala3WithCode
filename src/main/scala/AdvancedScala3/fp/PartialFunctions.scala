package AdvancedScala3.fp

package com.rockthejvm.part2afp

/**
 * A Partial Function is a function that is only defined for a subset of possible inputs, not for all possible inputs.
 * In other words:
 * It works only for specific values.
 * For inputs outside that specific set, the function is undefined or may throw an error if called.
 *
 * Think of a vending machine:
 * If you press button 1 or 2, you get a drink.
 * If you press button 3 or 4, nothing happens — the machine doesn't know what to do.
 * The vending machine behaves like a partial function:
 * Defined for buttons 1 and 2.
 * Undefined for buttons 3 and 4.
 *
 *
 * | Concept           | Total Function                      | Partial Function                     |
 * | ----------------- | ----------------------------------- | ------------------------------------ |
 * | **Definition**    | Defined for **all** possible inputs | Defined for **some** inputs only     |
 * | **Example**       | `x => x + 1` (works for all Ints)   | `x => 1/x` (undefined for x = 0)     |
 * | **Scala Support** | Regular function                    | Special `PartialFunction` trait used |
 */
object PartialFunctions {

  def main(args: Array[String]): Unit = {

    // Total Function Example
    val aFunction: Int => Int = x => x + 1
    println(aFunction(5)) // Output: 6

    // Fussy Function Example (throws exception for unexpected inputs)
    val aFussyFunction = (x: Int) =>
      if (x == 1) 42
      else if (x == 2) 56
      else if (x == 5) 999
      else throw new RuntimeException("no suitable cases possible")

    println(aFussyFunction(1)) // Output: 42

    // Fussy Function with Pattern Matching
    val aFussyFunction_v2 = (x: Int) => x match {
      case 1 => 42
      case 2 => 56
      case 5 => 999
      case _ => throw new RuntimeException("no suitable cases possible")
    }
    println(aFussyFunction_v2(2)) // Output: 56

    // Partial Function - Only defined for specific inputs
    val aPartialFunction: PartialFunction[Int, Int] = {
      case 1 => 42
      case 2 => 56
      case 5 => 999
    }

    println(aPartialFunction(2)) // Output: 56

    // Checking if partial function is defined for input 37
    println(aPartialFunction.isDefinedAt(37)) // Output: false

    // Lift partial function to a total function returning Option
    val liftedPF = aPartialFunction.lift
    println(liftedPF(5))  // Output: Some(999)
    println(liftedPF(37)) // Output: None

    // Chaining partial functions using orElse
    val anotherPF: PartialFunction[Int, Int] = {
      case 45 => 86
    }
    val pfChain = aPartialFunction.orElse(anotherPF)
    println(pfChain(45)) // Output: 86

    // ------------------ Partial Functions with Collections ------------------

    val aList = List(1, 2, 3, 4)

    val aChangedList = aList.map(x => x match {
      case 1 => 4
      case 2 => 3
      case 3 => 45
      case 4 => 67
      case _ => 0
    })
    println(aChangedList) // Output: List(4, 3, 45, 67)

    // Using Partial Function directly in map (cleaner)
    val aChangedList_v2 = aList.map {
      case 1 => 4
      case 2 => 3
      case 3 => 45
      case 4 => 67
      case _ => 0
    }
    println(aChangedList_v2) // Output: List(4, 3, 45, 67)

    // ------------------ Pattern Matching with Case Classes ------------------

    case class Person(name: String, age: Int)

    val someKids = List(
      Person("Alice", 3),
      Person("Bobbie", 5),
      Person("Jane", 4)
    )

    // Increase age of all kids by 1
    val kidsGrowingUp = someKids.map {
      case Person(name, age) => Person(name, age + 1)
    }
    println(kidsGrowingUp) // Output: List(Person(Alice,4), Person(Bobbie,6), Person(Jane,5))
  }
}
