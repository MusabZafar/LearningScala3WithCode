package Basics

object Expressions extends App{

  //Assignment: Compute Final Price with Tax and Discount

  /**
   * You're writing a small Scala program to calculate the final price of a product:
   * It starts with a base price.
   * You need to:
   * Add tax (e.g., 10%).
   * Subtract a discount (e.g., 5%).
   * Use a code block to perform this logic and store the result in a variable called finalPrice.
   */

  /**
   * ✅ Requirements:
   * Define basePrice as a val.
   * Inside a code block:
   * Define tax as 10% of basePrice.
   * Define discount as 5% of basePrice.
   * Return the final price: basePrice + tax - discount.
   * Assign the result of the block to a val finalPrice.
   * Print finalPrice.
   */

  val basePrice = 100.0
//  val finalPrice = {
//    val tax = basePrice * 0.1
//    val discount = basePrice * 0.05
//    basePrice + tax - discount
//  }

  def calculateFinalPrice(basePrice: Double): Double = {
    val finalPrice = {
      val tax = basePrice * 0.10 // 10% tax
      val discount = basePrice * 0.05 // 5% discount
      basePrice + tax - discount // return value of the block
    }

    finalPrice
  }
  val price = calculateFinalPrice(100.0)
  println(s"Final price is: $$price")
  println(s"Final price is: $$${price}")






  val x=1+2
  println(x)

  //check 1 =x if not return false
  println(1 == x)

  println(1 != x)

  println(!(1 ==x))

  var avariavle=2
  avariavle +=3
  println(avariavle)

  // Instructions Vs Expression
  /**
   * Instruction (DO) are something that you tell the computer to do.
   * For Example: change a variable print to the console, do this or do that in imperative languages like java/python
   * So you basically always tell the computer, do this, do that, compute this, computer that, show this to the console,
   * print this to the console, send this to the server and so on and so forth
   *
   * Expersion (VALUE) is something that has a value or and or a type.
   * In SCala and a functional programming in general, we'll think in terms of expersions. That is, every single bit of
   * your code will compute a value like
   */

  val aCondition=true
  val aConditionValue= if (aCondition) 5 else 3
  println(aConditionValue)
  println(if (aCondition) 5 else 3)

  var i=0
  while (i<10){
    println(i)
    i +=1
  }
  // Never write this again. Because its imperitive stylr

  //Everything in Scala is an Expression
  val aWeirdValue=(avariavle =3) // Unit === void

  /**
   * What is a Code Block?
   * A code block is defined using curly braces {}, and it:
   * Contains one or more expressions.
   * Returns the value of the last expression automatically.
   */
  {
    val x = 2
    val y = 3
    x + y // this is the value of the block
  }
  //The value of the block is 5 because that’s the result of the last line (x + y).
  val age = 20
  val category = {
    if (age < 13) "child"
    else if (age < 20) "teen"
    else "adult"
  }
  println(category) // Output: adult
//Here, result gets the value 20, which is the result of a * b.
    val ageOfAPerson: Int = 20
    val categoryOfAPerson: String = {
    if (ageOfAPerson < 13) "child"
    else if (ageOfAPerson < 20) "teen"
    else "adult"
  }
  println(categoryOfAPerson) // Output: adult
//The block returns the string depending on the evaluated if expression.

  /**
   * Why Use Code Blocks?
   * Scoping: Variables inside a block are local to the block.
   * Expression-oriented programming: You can use blocks to return computed values without mutating state.
   * Cleaner Logic: Helpful when you want to assign a complex calculation to a variable.
   */
}



