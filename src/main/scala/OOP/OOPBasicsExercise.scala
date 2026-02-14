package OOP

/**
 * Novel and a writer
 *
 * Writer: first name, surname, year
 *      -method full name
 *
 * Novel: name, year of release, author
 *    -authorAge
 *    -isWrittenBy(author)
 *    -copy (new year of release) = new instance of Novel
*/
/**
 * Counter Class
 *    -receive an int value
 *    -method current count
 *    -method to increment/decrement =>new counter
 *    -overload inc/dec to receive an amount
*/

/**
 * A class representing a writer.
 *
 * @param firstName The writer's first name
 * @param surname   The writer's surname
 * @param year      The writer's birth year
 */
class Writer(val firstName: String, val surname: String, val year: Int) {
	/**
	 * Returns the full name of the writer.
	 */
	def fullName(): String = s"$firstName $surname"
}

/**
 * A class representing a novel.
 *
 * @param name   Name of the novel
 * @param year   Year of release
 * @param author The author of the novel (Writer)
 */
class Novel(val name: String, val year: Int, val author: Writer) {
	/**
	 * Returns the author's age when the novel was released.
	 */
	def authorAge(): Int = year - author.year

	/**
	 * Checks if a given writer is the author of this novel.
	 */
	def isWrittenBy(writer: Writer): Boolean = writer == author

	/**
	 * Creates a new copy of this novel with a different release year.
	 */
	def copy(newYear: Int): Novel = new Novel(name, newYear, author)
}

/**
 * A simple counter class representing an immutable counter.
 *
 * @param count The initial count value
 */
class Counter(val count: Int) {
	/**
	 * Returns the current count.
	 */
	def current: Int = count

	/**
	 * Increments the counter by 1.
	 */
	def inc(): Counter = new Counter(count + 1)

	/**
	 * Decrements the counter by 1.
	 */
	def dec(): Counter = new Counter(count - 1)

	/**
	 * Increments the counter by a given amount.
	 */
	def inc(amount: Int): Counter = new Counter(count + amount)

	/**
	 * Decrements the counter by a given amount.
	 */
	def dec(amount: Int): Counter = new Counter(count - amount)
}

/**
 * The main application entry point demonstrating Writer, Novel, and Counter.
 */
object Main {
	def main(args: Array[String]): Unit = {
		// Writer and Novel Demo
		val writer = new Writer("George", "Orwell", 1903)
		val novel = new Novel("1984", 1949, writer)

		println("---- Writer and Novel ----")
		println(s"Author: ${writer.fullName()}")
		println(s"Book: ${novel.name} (${novel.year})")
		println(s"Author age at release: ${novel.authorAge()}")
		println(s"Is written by Orwell? ${novel.isWrittenBy(writer)}")

		val updatedNovel = novel.copy(2024)
		println(s"Reprinted Edition Year: ${updatedNovel.year}")

		println("\n---- Counter ----")
		val counter = new Counter(10)
		println(s"Initial count: ${counter.current}")
		println(s"Incremented once: ${counter.inc().current}")
		println(s"Decremented by 2: ${counter.dec(2).current}")
		println(s"Incremented by 5: ${counter.inc(5).current}")
	}
}
