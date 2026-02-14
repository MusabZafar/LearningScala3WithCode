package OOP

/**
 * Demonstrates real-world usage of traits in Scala.
 * Scenario: Modeling Smart Devices (Phone, Tablet, Laptop)
 *
 * Traits covered:
 * - Abstract trait (Rechargeable)
 * - Trait with default implementation (Connectable)
 * - Multiple traits in one class
 * - Trait stacking with super calls (Logger)
 * - Mixing traits with abstract class
 */
object SmartDeviceExample extends App {

	/**
	 * Abstract base class for all smart devices.
	 * - Contains abstract method `deviceInfo()`
	 */
	abstract class SmartDevice {
		val brand: String

		def deviceInfo(): String
	}

	/**
	 * Abstract Trait representing a rechargeable capability.
	 *
	 * All devices that can be recharged must implement this.
	 */
	trait Rechargeable {
		def recharge(): String // abstract method
	}

	/**
	 * Trait with default implementation.
	 *
	 * Devices that can connect to networks implement this.
	 */
	trait Connectable {
		def connectToWiFi(): String = "Connected to Wi-Fi"
	}

	/**
	 * Trait for logging activity.
	 * Demonstrates trait stacking using `super`.
	 */
	trait Logger {
		def log(message: String): Unit = println(s"[LOG] $message")
	}

	/**
	 * Extended logger with timestamp.
	 * Uses `super` to call parent log method — shows trait stacking.
	 */
	trait TimestampLogger extends Logger {
		override def log(message: String): Unit = {
			val timestamp = java.time.LocalTime.now()
			super.log(s"$timestamp: $message")
		}
	}

	/**
	 * A smartphone that can:
	 * - Recharge
	 * - Connect to Wi-Fi
	 * - Log activity with timestamps
	 */
	class Phone(val brand: String)
		extends SmartDevice
			with Rechargeable
			with Connectable
			with TimestampLogger {

		override def deviceInfo(): String = s"Smartphone by $brand"

		override def recharge(): String = "Phone is recharging..."
	}

	/**
	 * A tablet that only implements basic logging and recharge.
	 */
	class Tablet(val brand: String)
		extends SmartDevice
			with Rechargeable
			with Logger {

		override def deviceInfo(): String = s"Tablet from $brand"

		override def recharge(): String = "Tablet is charging..."
	}

	/**
	 * A laptop that connects to Wi-Fi and supports advanced logging.
	 */
	class Laptop(val brand: String)
		extends SmartDevice
			with Rechargeable
			with Connectable
			with TimestampLogger {

		override def deviceInfo(): String = s"Laptop by $brand"

		override def recharge(): String = "Laptop is plugged in..."
	}

	// Test objects
	val phone = new Phone("Samsung")
	val tablet = new Tablet("Lenovo")
	val laptop = new Laptop("Apple")

	println(phone.deviceInfo())
	println(phone.recharge())
	println(phone.connectToWiFi())
	phone.log("Phone booted.")

	println("\n---\n")

	println(tablet.deviceInfo())
	println(tablet.recharge())
	tablet.log("Tablet update completed.")

	println("\n---\n")

	println(laptop.deviceInfo())
	println(laptop.recharge())
	println(laptop.connectToWiFi())
	laptop.log("Laptop backup completed.")
}
/*
| Trait Name        | Type                            | Purpose                       |
| ----------------- | ------------------------------- | ----------------------------- |
| `Rechargeable`    | Abstract Trait                  | Must implement `recharge()`   |
| `Connectable`     | Trait with default method       | `connectToWiFi()` is reusable |
| `Logger`          | Base logging trait              | Defines `log()`               |
| `TimestampLogger` | Extended trait (trait stacking) | Adds timestamp to logs        |

*/