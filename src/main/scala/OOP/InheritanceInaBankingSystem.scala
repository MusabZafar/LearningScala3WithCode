package OOP

/**
 * Base class for all bank accounts.
 * Demonstrates:
 * - Constructor
 * - Method to be overridden
 * - Final method (cannot be overridden)
 */
sealed class BankAccount(val accountNumber: String, val balance: Double) {

	/**
	 * Method to describe the account — meant to be overridden.
	 */
	def describe(): String =
		s"Account $accountNumber has balance $$${balance}"

	/**
	 * Final method: cannot be overridden by subclasses.
	 */
	final def bankName(): String = "OpenAI Bank"
}

/**
 * A savings account — inherits from BankAccount.
 * Demonstrates:
 * - Constructor chaining
 * - Overriding
 * - Using `super`
 */
class SavingsAccount(accountNumber: String, balance: Double, val interestRate: Double)
	extends BankAccount(accountNumber, balance) {

	/**
	 * Overriding the describe method and using `super` to extend it.
	 */
	override def describe(): String =
		super.describe() + s" with interest rate of $interestRate%"
}

/**
 * A checking account with transaction fee.
 * Demonstrates method overriding and sealed class inheritance.
 */
class CheckingAccount(accountNumber: String, balance: Double, val fee: Double)
	extends BankAccount(accountNumber, balance) {

	override def describe(): String =
		s"Checking account $accountNumber has $$${balance} and fee $$${fee}"
}

/**
 * A special fixed-deposit account that cannot be subclassed.
 */
final class FixedDepositAccount(accountNumber: String, balance: Double, val termInYears: Int)
	extends BankAccount(accountNumber, balance) {

	override def describe(): String =
		s"Fixed Deposit $accountNumber has $$${balance} locked for $termInYears years"
}

object BankApp extends App {

	// Type substitution (polymorphism)
	val accounts: List[BankAccount] = List(
		new SavingsAccount("SAV123", 5000.0, 3.5),
		new CheckingAccount("CHK456", 2000.0, 2.0),
		new FixedDepositAccount("FD789", 10000.0, 5)
	)

	// Iterate and print account details (dynamic dispatch)
	accounts.foreach { acc =>
		println(acc.describe()) // overridden method
		println("Bank: " + acc.bankName()) // final method from superclass
		println("-----------")
	}

	// Attempt to extend FixedDepositAccount here would cause compiler error
	// class SubFD extends FixedDepositAccount(...) ❌ Not allowed
}

