package OOP

/**
 * Demonstrates real-world use of abstract classes in Scala.
 *
 * Scenario:
 * - Banking system with various account types.
 * - Shared logic and abstract methods defined in the base class.
 * - Specialized behavior provided in subclasses.
 */
object BankingExample extends App {

	/**
	 * Abstract class representing a general bank account.
	 *
	 * Purpose:
	 * - Cannot be instantiated directly.
	 * - Provides a common template for all account types.
	 * - Combines both abstract (unimplemented) and concrete (implemented) members.
	 */
	abstract class BankAccount {

		/** Abstract field for account number (must be implemented in subclass) */
		val accountNumber: String

		/** Abstract field for balance (must be implemented in subclass) */
		var balance: Double

		/** Abstract method that each subclass must implement for specific behavior */
		def accountType(): String

		/** Concrete method shared across all account types */
		def deposit(amount: Double): Unit = {
			balance += amount
			println(s"Deposited $$${amount}. New balance: $$${balance}")
		}

		/** Concrete method for printing account summary */
		def printSummary(): Unit = {
//			println(s"$accountType Account: $accountNumber, Balance: $$${balance}")
		}

		/** Final method — subclasses cannot override this */
		final def bankName(): String = "OpenAI National Bank"
	}

	/**
	 * A checking account class extending the abstract BankAccount.
	 * Implements the abstract members and provides specific logic.
	 */
	class CheckingAccount(val accountNumber: String, var balance: Double, val fee: Double) extends BankAccount {

		/** Specific type label */
		override def accountType(): String = "Checking"

		/** Withdraw method specific to checking (includes fee) */
		def withdraw(amount: Double): Unit = {
			val total = amount + fee
			if (total <= balance) {
				balance -= total
				println(s"Withdrawn $$${amount} with fee $$${fee}. Remaining: $$${balance}")
			} else {
				println("Insufficient funds.")
			}
		}
	}

	/**
	 * A savings account class extending the abstract BankAccount.
	 * Includes interest rate logic and customized summary.
	 */
	class SavingsAccount(val accountNumber: String, var balance: Double, val interestRate: Double) extends BankAccount {

		override def accountType(): String = "Savings"

		/** Withdraw method without fees */
		def withdraw(amount: Double): Unit = {
			if (amount <= balance) {
				balance -= amount
				println(s"Withdrawn $$${amount}. Remaining balance: $$${balance}")
			} else {
				println("Not enough funds in savings.")
			}
		}

		/** Additional behavior: apply interest */
		def applyInterest(): Unit = {
			val interest = balance * interestRate / 100
			balance += interest
			println(s"Applied interest $$${interest}. New balance: $$${balance}")
		}
	}

	/**
	 * Final subclass of BankAccount.
	 * Cannot be extended further — secure fixed deposit account.
	 */
	final class FixedDeposit(val accountNumber: String, var balance: Double, val term: Int) extends BankAccount {

		override def accountType(): String = "Fixed Deposit"

		/** No withdrawal allowed */
		def withdraw(): Unit = println("Withdrawal not allowed before maturity.")
	}

	// Polymorphic list of accounts
	val accounts: List[BankAccount] = List(
		new CheckingAccount("CHK001", 2000.0, 1.5),
		new SavingsAccount("SAV002", 5000.0, 3.0),
		new FixedDeposit("FD003", 10000.0, 5)
	)

	// Using polymorphism to operate on different accounts
	accounts.foreach { acc =>
		println(s"\nAccount Summary:")
		acc.printSummary()
		println("Bank: " + acc.bankName())
		acc.deposit(500)
	}

	println("\n=== Custom Operations ===")

	val savings = new SavingsAccount("SAV100", 8000.0, 2.5)
	savings.printSummary()
	savings.withdraw(2000)
	savings.applyInterest()

	val checking = new CheckingAccount("CHK200", 1500.0, 2.0)
	checking.printSummary()
	checking.withdraw(300)

	val fixed = new FixedDeposit("FD500", 12000.0, 3)
	fixed.printSummary()
	fixed.withdraw()
}


/*

| Feature                | Where in Code                       |
| ---------------------- | ----------------------------------- |
| Abstract class         | `abstract class BankAccount`        |
| Abstract fields        | `val accountNumber`, `var balance`  |
| Abstract method        | `def accountType()`                 |
| Concrete method        | `deposit()`, `printSummary()`       |
| Final method           | `final def bankName()`              |
| Subclass with override | `CheckingAccount`, `SavingsAccount` |
| Final subclass         | `final class FixedDeposit`          |
| Polymorphism           | `List[BankAccount]`                 |


*/