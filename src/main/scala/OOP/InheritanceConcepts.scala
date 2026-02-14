package OOP

/**
 * Single Class Inheritance
 * Scala supports single inheritance, meaning a class can only extend one concrete class, but can mix in multiple traits.
*/
class Animal1 {
	def sound(): String = "Generic sound"
}

class Dog extends Animal1 {
	def bark(): String = "Bark!"
}
/**
 * Constructors in Inheritance
 * When a subclass extends a class with parameters, it must call the parent constructor.
*/
	class Person(val name: String)

	class Student(name: String, val grade: Int) extends Person(name)

	val s = new Student("Ayaan", 10)
//	println(s.name)   // Inherited from Person
			//✅ Constructor chaining happens: Student calls Person's constructor.

/**
 * Overriding in Inheritance
 * Use override to change inherited members.
*/
class Animal {
	def speak(): String = "Animal sound"
}

class Cat extends Animal {
	override def speak(): String = "Meow"
}
//🔒 You must use override to avoid silent errors.
/**
 * Type Substitution (Polymorphism)
 * A child object can be referenced by a parent type — this is subtyping polymorphism.
*/
val a: Animal = new Cat()
//println(a.speak())  // Output: Meow
//This allows dynamic dispatch — the actual method called depends on the object, not the type of reference.

/**
 * Using super to Access Parent Method
 * You can use super to call the parent class's version of a method.
*/
class Dogs extends Animal {
	override def speak(): String = super.speak() + " and also Woof"
}
//📌 Useful for extending behavior, not replacing it entirely.
/**
 * Preventing Overrides
 * Scala gives 3 ways to prevent overriding, to make code more secure and predictable.
*/
class Animal3 {
	final def species: String = "Animal"
}
//✅ Now no subclass can override species.
/**
 * final on the Class
*/
final class Human
// class Developer extends Human  ❌ Not allowed
//✅ Completely prevents inheritance.

/**
 * sealed Classes
*/
sealed class Shape

class Circle extends Shape
class Square extends Shape
/**
 * You can only extend it in the same file.
 * Helps controlled inheritance, especially with match expressions.
 */

/*
| Concept                | Keyword        | Description                                     |
| ---------------------- | -------------- | ----------------------------------------------- |
| Single inheritance     | `extends`      | Class can inherit one parent class              |
| Constructor chaining   | `Class(args)`  | Child must call parent’s constructor            |
| Method override        | `override`     | Redefines behavior in child class               |
| Polymorphism           | Parent type    | Subclass object used via superclass reference   |
| Super call             | `super.method` | Call method from superclass                     |
| Prevent override       | `final`        | Prevents members or class from being overridden |
| Controlled inheritance | `sealed`       | Only allow subclasses in the same file          |

*/