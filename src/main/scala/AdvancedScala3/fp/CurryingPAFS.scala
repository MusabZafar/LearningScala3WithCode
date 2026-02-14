package AdvancedScala3.fp

object CurryingPAFs {

  /**
   * CURRYING
   * Currying transforms a function taking multiple arguments into a sequence of functions, each taking one argument.
   */
  // curried function: takes an Int and returns a function from Int => Int
  val superAdder: Int => Int => Int =
    x => y => x + y

  val add3: Int => Int = superAdder(3) // partially applied, resulting in y => 3 + y
  val eight = add3(5) // evaluates to 8
  val eight_v2 = superAdder(3)(5) // directly evaluating both parameters, also 8

  /**
   * CURRIED METHODS
   * Methods can be defined directly in a curried format in Scala
   */
  def curriedAdder(x: Int)(y: Int): Int =
    x + y

  /**
   * ETA-EXPANSION
   * Methods in Scala are not the same as functions. To pass methods as functions, we convert methods to function values.
   */
  val add4 = curriedAdder(4) // eta-expanded, partial application
  val nine = add4(5) // evaluates to 9

  // Simple method
  def increment(x: Int): Int = x + 1

  val aList = List(1,2,3)
  val anIncrementedList = aList.map(increment) // eta-expansion automatically converts method to function

  /**
   * USING UNDERSCORES IN ETA-EXPANSION
   * Underscores help create functions from methods specifying precisely which arguments remain variable
   */
  def concatenator(a: String, b: String, c: String): String = a + b + c

  val insertName = concatenator(
    "Hello, my name is ",
    _: String, // only the second argument remains variable
    ", I'm going to show you a nice Scala trick."
  ) // equivalent to (x: String) => concatenator("Hello...", x, "...Scala trick.")

  val danielsGreeting = insertName("Daniel") // evaluates to the full greeting with "Daniel" in it

  // multiple underscores for more flexibility
  val fillInTheBlanks = concatenator(_: String, "Daniel", _: String)
  // equivalent to (x: String, y: String) => concatenator(x, "Daniel", y)

  val danielsGreeting_v2 = fillInTheBlanks("Hi, ", "how are you?")

  /**
   * EXERCISES
   */

  // different ways to partially apply functions/methods
  val simpleAddFunction = (x: Int, y: Int) => x + y
  def simpleAddMethod(x: Int, y: Int) = x + y
  def curriedMethod(x: Int)(y: Int) = x + y

  // obtain add7: x => x + 7
  val add7 = (x: Int) => simpleAddFunction(x, 7)
  val add7_v2 = (x: Int) => simpleAddMethod(x, 7)
  val add7_v3 = (x: Int) => curriedMethod(7)(x)
  val add7_v4 = curriedMethod(7) // directly eta-expanded
  val add7_v5 = simpleAddMethod(7, _) // underscore partial application
  val add7_v6 = simpleAddMethod(_, 7) // changing order of parameters
  val add7_v7 = simpleAddFunction.curried(7) // currying the function explicitly

  // curried formatting method for numbers
  def curriedFormatter(fmt: String)(number: Double): String = fmt.format(number)

  val someDecimals = List(Math.PI, Math.E, 1, 9.8, 1.3e-12)

  /**
   * METHODS VS FUNCTIONS, BY-NAME VS 0-LAMBDA
   * By-name parameters are evaluated each time they're accessed.
   * 0-lambda parameters explicitly pass functions without arguments.
   */
  def byName(n: => Int) = n + 1 // parameter evaluated every time 'n' is used
  def byLambda(f: () => Int) = f() + 1 // parameter explicitly a lambda/function

  def method: Int = 42 // no parentheses
  def parenMethod(): Int = 42 // method with empty parentheses

  byName(23) // ok, evaluates to 24
  byName(method) // ok, method invoked here, evaluates to 43
  byName(parenMethod()) // ok, evaluates to 43
  // byName(parenMethod) // not allowed, method has parentheses
  byName((() => 42)()) // ok, lambda explicitly invoked, evaluates to 43

  // byLambda(23) // not allowed, expects lambda
  // byLambda(method) // not allowed, method without parentheses can't eta-expand
  byLambda(parenMethod) // allowed, eta-expansion occurs, evaluates to 43
  byLambda(() => 42) // explicitly passing lambda
  byLambda(() => parenMethod()) // ok, lambda wrapping method call

  /**
   * MAIN METHOD: Executing examples with formatted output
   */
  def main(args: Array[String]): Unit = {
    // prints decimals formatted with 2 decimal places
    println(someDecimals.map(curriedFormatter("%4.2f")))

    // prints decimals formatted with 6 decimal places, width 8
    println(someDecimals.map(curriedFormatter("%8.6f")))

    // prints decimals formatted with 14 decimal places, width 16
    println(someDecimals.map(curriedFormatter("%16.14f")))
  }
}