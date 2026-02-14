package Basics

import scala.util.Random

/**
 * Call-by-Value	Argument is evaluated before function call. Value is passed in.
 *
 * As soon as I get the request, I fetch the data and send the notification right away, even if the user won’t check it
 * You cook the food and send a rider before the user confirms the order 🍔🚴
 * Use it when:
 * Your argument is cheap to compute (e.g., a number).
 * The argument is used multiple times, but you want it evaluated only once.
 * You care about performance and stability (e.g., random values should not change).
 *
 * Call-by-Name	Argument is not evaluated until used in the function. Re-evaluated each time.
 *
 * The => symbol in call-by-name is what makes the whole feature work — it's not just syntax, it changes how and when the argument is evaluated.
 * We use => to tell Scala:
 * "Do not evaluate this argument when the function is called. Evaluate it only when (and if) it’s used inside the function."
 *
 * def printMessage(x: => String): Unit = {
 * println("Inside function")
 * println(x)
 * }
 * The => String means:
 * The function takes an expression that returns a String, but…
 * It won’t run that expression until you actually use x.
 *
 * You wait until the user presses "Order Now", then cook and send it 👩‍🍳🕒
 * Don’t fetch data or send anything unless the user opens the app.
 * Use it when:
 * You want to delay evaluation of an expression (like a condition).
 * You want to avoid unnecessary computation unless it's really needed.
 * You want to control side effects (e.g., logging, random generation, I/O).
 * You want lazy evaluation behavior, like lazy val.
 */
object CallByValueAndCallByName extends App{
	def calledByValue(x: Long):Unit={
		println("by valuse" + x)
		println("by valuse" + x)
	}

	def calledByName(x: => Long): Unit = {
		println("by name: " + System.nanoTime())
		println("by name: " + System.nanoTime())
	}

	/**
	 * Call-by-Value: When You Always Need the Result
	 * 📦 Use Case: API Request Logging
	 * Suppose you're building an analytics system. You always log the request type, so no need to delay anything.
	 */
	def logRequest(requestId: String): Unit = {
		println(s"[LOG] Handling request: $requestId")
	}

//	val id = generateRequestId() // Call-by-value
//	logRequest(id)
/*
Why Call-by-Value?
generateRequestId() is fast and always needed.
✅ You want to evaluate it right away.
 */

	/**
	 * Call-by-Name: Avoiding Unnecessary Computation
	 * 🕵️ Use Case: Conditional Debug Logging
	 * Suppose you’re writing a logging utility and want to avoid computing complex debug info unless debugging is turned on.
	 */
	def debugLog(message: => String, enabled: Boolean): Unit = {
		if (enabled) println(message)
	}

	def expensiveComputation(): String = {
		println("Running expensive computation...")
		"Computed Result"
	}

	debugLog(expensiveComputation(), enabled = false) // Nothing printed
/*
Why Call-by-Name?
✅ expensiveComputation() is only evaluated if enabled = true.

Saves CPU, avoids logs you don’t need.
 */
	/**
	 * Use Case 1: Displaying Account Balance
	 * ✅ Use Call-by-Value
	 * 💡 Why?
	 * You always need the balance to show the user.
	 * It’s a simple, cheap lookup.
	 * ✅ Use call-by-value when the result is definitely needed.
	 */
	def showBalance(balance: Double): Unit = {
		println(s"Your balance is: $$${balance}")
	}

//	val userBalance = fetchBalanceFromDatabase() // Eagerly fetched
//	showBalance(userBalance)

	/**
	 * Use Case 2: Send Notification If Overdrawn
	 * ✅ Use Call-by-Name
	 * 💡 Why?
	 * Only generate the message if needed (i.e., account is negative).
	 *
	 * ✅ Use call-by-name to delay and avoid unnecessary computation.
	 */
	def notifyIfOverdrawn(message: => String, balance: Double): Unit = {
		if (balance < 0) println("🔔 " + message)
	}

	def generateOverdraftMessage(): String = {
		println("📨 Generating overdraft message...")
		"Your account is overdrawn!"
	}

	val balance = -150.0
	notifyIfOverdrawn(generateOverdraftMessage(), balance)

	/**]
	 * 🔐 Use Case 3: Logging Login Attempts with Audit Trail
	 * ✅ Use Call-by-Name
	 * 💡 Why?
	 * Only log the action if it's unsuccessful.
	 * The timestamp string is generated only if needed.
	 * ✅ Use call-by-name to skip logging logic on success.
	 */
	def auditLog(action: => String, success: Boolean): Unit = {
		if (!success) println("[AUDIT] Failed action: " + action)
	}

	/**
	 * 🧾 Use Case 4: Transaction Tax Calculation
	 * ✅ Use Call-by-Value
	 * 💡 Why?
	 * Tax needs to be applied every time you calculate a net amount.
	 * ✅ Use call-by-value for mandatory business logic.
	 */
	def calculateNetAmount(amount: Double): Double = {
		val tax = 0.1 * amount
		amount - tax
	}

	/**
	 * Functionality	Use	Why?
	 * Show balance on home screen	Value	Always required
	 * Notify only if account overdrawn	Name	Avoid message generation if balance is okay
	 * Retry a fund transfer until it succeeds	Name	Re-run the logic each time
	 * Always calculate tax on withdrawal	Value	Core logic needed every time
	 * Log only failed logins for audit	Name	Don’t log on success — save effort
	 */

	/**
	 * ✅ 1. notifyIfOverdrawn (Call-by-Name)
	 * Takes balance: Double and message: => String
	 *
	 * If balance is less than 0, print the message.
	 *
	 * If balance is fine, don’t evaluate or print the message.
	 *
	 * 🔧 Requirements:
	 * Use call-by-name for message
	 *
	 * Try passing in a println(...) or a function that prints something
	 *
	 * ✅ 2. retryTransfer (Call-by-Name)
	 * Takes an attempts: Int and a transferAttempt: => Boolean
	 *
	 * Keep retrying until:
	 *
	 * transferAttempt succeeds (true)
	 *
	 * Or attempts run out
	 *
	 * 🔧 Requirements:
	 * Use call-by-name so the transfer logic runs each time
	 *
	 * Print something inside your transfer function so you can see retries
	 */

	// 1. Call-by-Name Example: Notify if Overdrawn
//	def notifyIfOverdrawn(message: => String, balance: Double): Unit = {
//		if (balance < 0) println("🔔 " + message)
//	}

	// 2. Call-by-Name Example: Retry Transfer
	def retryTransfer(attempts: Int)(transferAttempt: => Boolean): Boolean = {
		if (attempts <= 0) {
			println("❌ All attempts failed.")
			false
		} else if (transferAttempt) {
			println("✅ Transfer succeeded.")
			true
		} else {
			println(s"🔁 Retry left: ${attempts - 1}")
			retryTransfer(attempts - 1)(transferAttempt)
		}
	}

	// Example usage:
//	def generateOverdraftMessage(): String = {
//		println("📨 Generating overdraft message...")
//		"Your account is overdrawn!"
//	}

	// Call-by-Name behavior: message only generated when needed
	notifyIfOverdrawn(generateOverdraftMessage(), -100) // will print message
	notifyIfOverdrawn(generateOverdraftMessage(), 2500) // will NOT print or call function

	println("----")

	// Simulate bank transfer with random success
	retryTransfer(3) {
		println("💸 Attempting bank transfer...")
		Random.nextBoolean() // may succeed or fail randomly
	}

	/**
	 * 📨 Generating overdraft message...
	 * 🔔 Your account is overdrawn!
	 * ----
	 * 💸 Attempting bank transfer...
	 * 🔁 Retry left: 2
	 * 💸 Attempting bank transfer...
	 * ✅ Transfer succeeded.
	 *
	 *
	 * 📨 Generating overdraft message...
	 * 🔔 Your account is overdrawn!
	 * ----
	 * 💸 Attempting bank transfer...
	 * 🔁 Retry left: 2
	 * 💸 Attempting bank transfer...
	 * 🔁 Retry left: 1
	 * 💸 Attempting bank transfer...
	 * ❌ All attempts failed.
	 */
	/**
	 * The overdraft message is only printed if balance < 0.
	 *
	 * The transfer attempt is retried multiple times, and the block is re-evaluated each time due to call-by-name.
	 */

}
/**
 import scala.util.Random

 // -------------------------------
 // Call-by-Name: Notify If Overdrawn
 def notifyIfOverdrawn(message: => String, balance: Double): Unit = {
 if (balance < 0) println("🔔 " + message)
 }

 // Message generator (call-by-name)
 def generateOverdraftMessage(): String = {
 println("📨 Generating overdraft message...")
 "Your account is overdrawn! Please deposit funds immediately."
 }

 // -------------------------------
 // Enhanced retryTransfer with receipt
 def retryTransfer(attempts: Int)(transferAttempt: => Boolean): String = {
@annotation.tailrec
 def loop(remaining: Int, tried: Int): String = {
 if (remaining <= 0) {
 s"❌ Transfer failed after $tried attempts."
 } else if (transferAttempt) {
 val receipt = generateReceipt()
 s"✅ Transfer succeeded on attempt ${tried + 1}.\n$receipt"
 } else {
 println(s"🔁 Attempt ${tried + 1} failed. Retrying...")
 loop(remaining - 1, tried + 1)
 }
 }

 loop(attempts, 0)
 }

 // Receipt generator
 def generateReceipt(): String = {
 val txnId = Random.alphanumeric.take(10).mkString.toUpperCase
 s"""📄 Transaction Receipt
 |   ✔ Status: SUCCESS
 |   🆔 Transaction ID: $txnId
  |   📅 Timestamp: ${java.time.LocalDateTime.now()}
  |""".stripMargin
 }

 // -------------------------------
 // Try it out
 notifyIfOverdrawn(generateOverdraftMessage(), -75)
 println("----")

 // Try transfer 3 times
 val result = retryTransfer(3) {
 println("💸 Attempting bank transfer...")
 Random.nextBoolean()
 }

 println(result)

 */