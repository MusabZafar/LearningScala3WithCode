package OOP

/*
		head = first element of this list
		tail = remainder of the list
		isEmpty = is this list empty
		add(int) => new list with this element added
		toString => a string representation of the list
*/

/**
 * Abstract class representing a custom immutable singly linked list.
 * This list is designed to mimic the behavior of built-in lists in Scala,
 * with operations like head, tail, add, and string representation.
 */
abstract class MyList {

	/**
	 * @return the first element of the list
	 */
	def head: Int

	/**
	 * @return the rest of the list excluding the head
	 */
	def tail: MyList

	/**
	 * @return true if the list is empty, false otherwise
	 */
	def isEmpty: Boolean

	/**
	 * Adds a new element to the front of the list.
	 *
	 * @param element the new element to add
	 * @return a new list with the element prepended
	 */
	def add(element: Int): MyList

	/**
	 * Builds a string of all elements in the list.
	 * Used internally by toString.
	 */
	def printElements: String

	/**
	 * Converts the list into a string using polymorphic dispatch.
	 * Example: [ 1 2 3 ]
	 */
	override def toString: String = "[ " + printElements + " ]"
}

/**
 * Singleton object representing an empty list.
 * Implements all abstract methods of MyList.
 */
object Empty extends MyList {

	// Throws exception because there's no head in an empty list
	def head: Int = throw new NoSuchElementException("Head on empty list")

	// Throws exception because there's no tail in an empty list
	def tail: MyList = throw new NoSuchElementException("Tail on empty list")

	// Always true for the empty list
	def isEmpty: Boolean = true

	/**
	 * Adds the first element to the empty list, creating a new Cons node.
	 */
	def add(element: Int): MyList = new Cons(element, Empty)

	// No elements to print in an empty list
	def printElements: String = ""
}

/**
 * Class representing a non-empty list node.
 * Each node contains a head (value) and a tail (the rest of the list).
 */
final class Cons(h: Int, t: MyList) extends MyList {

	// Return the current element
	def head: Int = h

	// Return the rest of the list
	def tail: MyList = t

	// This is not the empty list
	def isEmpty: Boolean = false

	/**
	 * Adds a new element to the front of the list,
	 * creating a new Cons node with the new head.
	 *
	 * @param element the new value to add
	 * @return a new list with the new element prepended
	 */
	def add(element: Int): MyList = new Cons(element, this)

	/**
	 * Recursively constructs a string of all elements in the list.
	 * Example: "1 2 3"
	 */
	def printElements: String =
		if (t.isEmpty) s"$h"
		else s"$h ${t.printElements}"
}

/**
 * An App object that runs some example operations on the custom list.
 */
object ListTest extends App {

	// Create a list: 1 -> 2 -> 3 -> Empty
	val list = new Cons(1, new Cons(2, new Cons(3, Empty)))

	// Get the second element (2)
	println("Second element: " + list.tail.head)

	// Add a new element (4) to the front and print the new head
	println("New head after adding 4: " + list.add(4).head)

	// Check if the list is empty
	println("Is the list empty? " + list.isEmpty)

	// Print the full list
	println("Full list: " + list)
}