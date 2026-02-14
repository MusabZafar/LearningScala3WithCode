package OOP

/**
 * A sealed trait representing a general bank account.
 *
 * Purpose:
 * - Acts as the base interface for all types of bank accounts.
 * - Enforces a common structure and behavior: account number, balance, deposit, and withdraw.
 * - Being sealed restricts extension to this file only, ensuring safe pattern matching.
 */
sealed trait BankAccounts {
	/**
	 * Unique identifier for the account.
	 */
	def accountNumber: String

	/**
	 * Current balance of the account.
	 */
	def balance: Double

	/**
	 * Deposit operation that returns a new updated account with added amount.
	 *
	 * @param amount Amount to deposit
	 * @return A new instance of the account with updated balance
	 */
	def deposit(amount: Double): BankAccounts

	/**
	 * Withdraw operation that returns a new updated account after deduction.
	 *
	 * @param amount Amount to withdraw
	 * @return A new instance with updated balance or same account if insufficient funds
	 */
	def withdraw(amount: Double): BankAccounts
}

/**
 * Case class for SavingsAccount with an interest rate.
 *
 * Purpose:
 * - Represents a savings account with a balance and interest.
 * - Allows deposit and withdrawal with no fees.
 */
case class SavingsAccounts(accountNumber: String, balance: Double, interestRate: Double) extends BankAccounts {

	/**
	 * Adds the amount to the balance and returns a new account instance.
	 */
	def deposit(amount: Double): BankAccounts = copy(balance = balance + amount)

	/**
	 * Deducts the amount if sufficient balance is available, else returns the same account.
	 */
	def withdraw(amount: Double): BankAccounts =
		if (amount <= balance) copy(balance = balance - amount)
		else this  // Insufficient funds — return unchanged
}

/**
 * Case class for CheckingAccount with a transaction fee.
 *
 * Purpose:
 * - Represents a checking account where each withdrawal includes a fee.
 * - Allows deposit and withdrawal with fee adjustment.
 */
case class CheckingAccounts(accountNumber: String, balance: Double, fee: Double) extends BankAccounts {

	/**
	 * Adds the amount to the balance.
	 */
	def deposit(amount: Double): BankAccounts = copy(balance = balance + amount)

	/**
	 * Deducts the amount + fee if balance is sufficient, otherwise returns unchanged.
	 */
	def withdraw(amount: Double): BankAccounts = {
		val total = amount + fee
		if (total <= balance) copy(balance = balance - total)
		else this
	}
}

/**
 * Case class for FixedDepositAccount with lock-in term.
 *
 * Purpose:
 * - Represents a fixed deposit account that disallows withdrawals.
 * - Can only accept deposits, not allow early withdrawal.
 */
case class FixedDepositAccounts(accountNumber: String, balance: Double, termInYears: Int) extends BankAccounts {

	/**
	 * Adds the amount to the balance.
	 */
	def deposit(amount: Double): BankAccounts = copy(balance = balance + amount)

	/**
	 * Returns the same account — withdrawals not allowed for fixed deposits.
	 */
	def withdraw(amount: Double): BankAccounts = this
}

/**
 * Utility object to print human-readable summaries of accounts.
 *
 * Purpose:
 * - Uses pattern matching to print customized details based on account type.
 */
object AccountPrinter {

	/**
	 * Describes the account type and its current state.
	 *
	 * @param account Any type of BankAccounts
	 * @return A formatted string describing the account
	 */
	def describe(account: BankAccounts): String = account match {
		case SavingsAccounts(num, bal, rate) =>
			f"💰 Savings $num: $$${bal}%.2f | Interest: $rate%%"

		case CheckingAccounts(num, bal, fee) =>
			f"🏦 Checking $num: $$${bal}%.2f | Fee: $$${fee}%.2f"

		case FixedDepositAccounts(num, bal, term) =>
			f"🔒 Fixed $num: $$${bal}%.2f | Term: $term years"
	}
}

/**
 * Main application runner.
 *
 * Purpose:
 * - Creates sample accounts.
 * - Performs a series of deposit and withdrawal operations.
 * - Displays updated account info using AccountPrinter.
 */
object BankApps extends App {

	// Create three different accounts
	val acc1 = SavingsAccounts("SAV001", 5000.0, 3.0)
	val acc2 = CheckingAccounts("CHK002", 2000.0, 1.5)
	val acc3 = FixedDepositAccounts("FD003", 10000.0, 5)

	// Perform transactions
	val acc1Updated = acc1.deposit(1000).withdraw(200)  // +1000 -200 = 5800
	val acc2Updated = acc2.withdraw(500).deposit(100)   // -501.5 +100 = 1598.5
	val acc3Updated = acc3.withdraw(1000)               // ❌ withdrawal not allowed

	// Collect accounts for reporting
	val accounts = List(acc1Updated, acc2Updated, acc3Updated)

	// Print account summaries
	accounts.foreach { acc =>
		println(AccountPrinter.describe(acc))
		println("-----------")
	}
}
