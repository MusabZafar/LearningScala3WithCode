package Basics

//val: Immutable Value
val name="Musab"
val age = 25
// age = 30 // ❌ This will cause a compile-time error

/**
 * 🔸 var: Mutable Variable
 */
var count = 10

/**
 * lazy val: Evaluated Only When Needed (Lazy Evaluation)
 */
lazy val expensiveComputation = {
  println("Running computation...")
  42 * 100
}

/**
 * Initialized only when accessed for the first time.
 * Useful for expensive computations or avoiding side effects until necessary.
 * Like val, it’s immutable — but with deferred initialization.
 */
object Main {
  def main(args: Array[String]): Unit = {
    var score = 42
    score = 50
    println(score)

    lazy val message = {
      println("Initializing message")
      "Hello, Scala!"
    }
    // Nothing printed yet
    println("Before accessing message")
    println(message) // Now prints both lines

    //Output:
    //
//    Before accessing message
//    Initializing message
//      Hello, Scala !
  }
}

object VariablesValuesTypes extends App{
  val x:Int=43
  println(x)
  //Vals are immutable
  //the types of val are optional
  //Compiler can infer types

  val asString:String="Hello cutie"

  val asBoolean: Boolean=false
  val asChar:Char='a'
  val anInt:Int=x
  val asShort:Short=4613
  val asLong:Long=523222222222L
  //if we dont mention f in float compiler will take it as DOuble
  val asFLoat:Float=2.0f
  val asDouble:Double=3.14


  //Variables
  var aVariable:Int=4
  aVariable=6
}

