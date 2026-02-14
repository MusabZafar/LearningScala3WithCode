package Basics

object Functions extends App{
  def aFunction(a:String,b:Int):String={
    a + " " + b
  }
  println(aFunction("Hello",3))

  //you can call parameter less function by their name

  def aParameterLessFunction() : Int=42
  println(aParameterLessFunction())
//  println(aParameterLessFunction)

  def aRepeatedFunction(aString:String, n:Int):String={
    if (n ==1) aString
    else aString + aRepeatedFunction(aString, n-1)
  }
  println(aRepeatedFunction("hello",3))
  //When you need loops, use resursion.

  //🔹 What is an Auxiliary Function?
  /*
  An auxiliary function (also called a helper function) is just a regular function you define inside another function,
  class, or object to support some logic.It’s not a special keyword in Scala — the word “auxiliary” simply refers to
  its purpose: helping the main function stay clean, modular, and readable.
   */
  def isPrime(n:Int):Boolean={
    def isDivisible(divisor:Int):Boolean={
      n % divisor ==0
    }

    if(n<=1) false
    else !(2 until n).exists(isDivisible)
  }
  /*
  isDivisible is an auxiliary function defined inside isPrime.
  It helps check if n is divisible by a given number.
  We use it inside a loop: exists(isDivisible).

  When Should You Use Auxiliary Functions?
``Use them when:
``You want to break down complex logic inside a larger function.
``You need a temporary function that’s not reused elsewhere.
``You want to keep variables scoped locally.
   */

  /**
   * A greeting FUnction (name, age) => "Hi, my name is $name and i am $age years old.
   * Factiorial Function 1 * 2 * 2 * ... * n
   * A Fibonacci Function
   * f(1) =1
   * f(2) =2
   * f(n) =f(n-1)+f(n-2)
   *
   * Test if a number is prime
   */
  // 1. Greeting Function
  def greetingForKids(name: String, age: Int): String =
    "Hi, my name is " + name + " and I am " + age + " years old"

  println(greetingForKids("Mariam", 8))
  // Output: Hi, my name is Mariam and I am 8 years old


  // 2. Factorial Function (Recursive)
  def factorial(n: Int): Int =
    if (n <= 0) 1
    else n * factorial(n - 1)

  println(factorial(3))
  // Output: 6


  // 3. Fibonacci Function (Recursive)
  def fibonacci(a: Int): Int =
    if (a <= 2) 1
    else fibonacci(a - 1) + fibonacci(a - 2)

  println(fibonacci(3))
  // Output: 2


  // 4. Prime Number Check using Auxiliary Function
  def isPrimeN(n: Int): Boolean = {

    def isPrimeUnit(t: Int): Boolean =
      if (t <= 1) true
      else n % t != 0 && isPrimeUnit(t - 1)

    isPrimeUnit(n / 2)
  }

  println(isPrimeN(7)) // Output: true
  println(isPrimeN(9)) // Output: false
 

}
