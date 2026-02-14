package Basics

/**
 * A default argument provides a value that will be used if no value is passed for that parameter.
 *
 * To avoid overloads.
 * To make parameters optional.
 * To provide sensible fallback values.
 *
 * Named arguments let you pass values to specific parameters by name, regardless of order.
 */
object DefaultArgs extends App {

	def trFact(n: Int, acc: Int =1): Int =
		if(n <= 1) acc
		else trFact( n-1, n* acc)
	val fact10=trFact(10)

	def savePicture(format:String = "jpg", width: Int= 1920, height:Int =1080):Unit=println("saving picture")
	savePicture(width = 400)

	/**
	 * ou want to change the value of a later/default argument,
	 * but leave the first argument unchanged (still default).
	 * And Scala gives you a compiler error when you try something like:
	 */
	def transfer(from: String = "Main", to: String = "Backup", amount: Double = 100.0) = {
		println(s"Transferring $$${amount} from $from to $to")
	}

	// ❌ Trying this will fail:
	transfer(to = "Emergency")
	// Error: missing arguments for parameter `from`




	//When using default arguments out of order, always name the ones before.
	def createUser(name: String = "Guest", role: String = "User", active: Boolean = true): Unit =
	createUser(role = "Admin") // ❌ Error
	createUser(name = "Guest", role = "Admin") // ✅ Works

	case class TransferSettings(from: String = "Main", to: String = "Backup", amount: Double = 100.0)

	val customTransfer = TransferSettings(to = "Emergency")
	println(customTransfer)


	/**
	 * pass in every leading argument
	 * name the arguments
	 *
	 * In Scala, when using default arguments, if you want to override a parameter that comes later in the function
	 * definition, you must also explicitly name all the earlier parameters, even if you're using their default values.
	 * This is because Scala evaluates arguments in order and does not allow skipping unnamed parameters. Named arguments
	 * make your intention clear to the compiler, ensuring correctness and readability when default and custom values
	 * are mixed in function calls.
	 */
}
