package OOP

/**
 * A class representing a bank account in a banking application.
 * It supports both all-arguments constructor (primary) and an auxiliary constructor.
 */
class BankAccount1(val accountNumber: String, val accountHolder: String, val balance: Double, val accountType: String) {

	/**
	 * Auxiliary Constructor (Secondary Constructor)
	 *
	 * Use Case:
	 * - When creating a new account with only account number and holder name.
	 * - Sets default balance to 0.0 and accountType to "Savings".
	 *
	 * This constructor internally calls the primary constructor.
	 */
	def this(accountNumber: String, accountHolder: String) = {
		this(accountNumber, accountHolder, 0.0, "Savings")
	}

	/**
	 * Method to print a formatted summary of the bank account.
	 * This demonstrates accessing constructor parameters and displaying them.
	 */
	def printSummary(): Unit = {
		println("📄 Account Summary:")
		println(s"   ➤ Account Holder : $accountHolder")
		println(s"   ➤ Account Number : $accountNumber")
		println(s"   ➤ Account Type   : $accountType")
		println(s"   ➤ Balance        : $$${balance}")
	}
}

object BankAppDemo extends App {

	/**
	 * Creating an account using the **all-arguments constructor**.
	 * Use Case:
	 * - Full data is available (e.g., from admin dashboard or external source).
	 */
	val fullAccount = new BankAccount1("00123456789", "Ayaan Khan", 2500.0, "Checking")
	fullAccount.printSummary()

	println("----------------------------------------------------")

	/**
	 * Creating an account using the **auxiliary constructor**.
	 * Use Case:
	 * - New user signs up with just a name and account number.
	 * - Default accountType = "Savings", balance = 0.0
	 */
	val basicAccount = new BankAccount1("00987654321", "Zara Fatima")
	basicAccount.printSummary()
}

/**
 * ✔ Primary Constructor (All-args):
 *    - Used when all account details are known.
 *    - Ideal for loading complete data from databases or APIs.
 *
 * ✔ Auxiliary Constructor (Secondary):
 *    - Used when only partial input is available.
 *    - Automatically fills in sensible defaults.
 *
 * 💡 Tip: You can define multiple auxiliary constructors to support various account creation scenarios.
 */

object OOBasics extends App{

	val person=new Person("Ali",30)
	println(person.x)
	person.greet("Musab")
	person.greet()

	class Person(name:String, val age:Int) {
		//Body
		val x=2

		print(1+3)

		//method
		def greet(name:String):Unit = println(s"${this.name} says: Hi, $name")

		//overloading
		def greet():Unit =println(s"Hi, I am $name")

		//multiple Constructors
		def this(name:String)=this(name,0)
		def this()=this("Musab ALi")
	}


}

