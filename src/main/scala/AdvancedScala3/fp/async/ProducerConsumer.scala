package AdvancedScala3.fp.async

import scala.collection.mutable
import scala.util.Random

object JVMThreadCommunication {
  def main(args: Array[String]): Unit = {
    ProdConsV4.start(4, 2, 5) // Start 4 producers, 2 consumers with a buffer of capacity 5
  }
}

/*
  Simple container to demonstrate communication between threads.
  The container holds a single Int value. 
  0 indicates that it's empty, any non-zero value indicates data present.
*/
class SimpleContainer {
  private var value: Int = 0 // Shared value container

  def isEmpty: Boolean =
    value == 0 // Check if the container is empty

  def set(newValue: Int): Unit =
    value = newValue // Set a new value in the container

  def get: Int = {
    val result = value
    value = 0 // Reset container after consumption
    result
  }
}

/*
  Version 1: One producer, one consumer, busy waiting approach.
  Consumer continuously checks if value is available.
  This wastes CPU cycles (inefficient).
*/
object ProdConsV1 {
  def start(): Unit = {
    val container = new SimpleContainer

    val consumer = new Thread(() => {
      println("[consumer] waiting...")
      while (container.isEmpty) {
        println("[consumer] waiting for a value...")
      }
      println(s"[consumer] I have consumed a value: ${container.get}")
    })

    val producer = new Thread(() => {
      println("[producer] computing...")
      Thread.sleep(500)
      val value = 42
      println(s"[producer] I am producing the value $value")
      container.set(value)
    })

    consumer.start()
    producer.start()
  }
}

/*
  Version 2: Uses wait/notify to avoid busy waiting.
  Consumer waits (releases lock) until notified by producer.
*/
object ProdConsV2 {
  def start(): Unit = {
    val container = new SimpleContainer

    val consumer = new Thread(() => {
      println("[consumer] waiting...")
      container.synchronized {
        if (container.isEmpty)
          container.wait() // Thread releases lock and suspends
        println(s"[consumer] I have consumed a value: ${container.get}")
      }
    })

    val producer = new Thread(() => {
      println("[producer] computing...")
      Thread.sleep(500)
      val value = 42
      container.synchronized {
        println(s"[producer] I am producing the value $value")
        container.set(value)
        container.notify() // Wake one waiting thread
      }
    })

    consumer.start()
    producer.start()
  }
}

/*
  Version 3: Shared buffer (queue) with fixed capacity.
  One producer, one consumer.
  Uses synchronized, wait, and notify.
*/
object ProdConsV3 {
  def start(containerCapacity: Int): Unit = {
    val buffer: mutable.Queue[Int] = new mutable.Queue[Int]

    val consumer = new Thread(() => {
      val random = new Random(System.nanoTime())
      while (true) {
        buffer.synchronized {
          if (buffer.isEmpty) {
            println("[consumer] buffer empty, waiting...")
            buffer.wait()
          }
          val x = buffer.dequeue()
          println(s"[consumer] Consumed $x")
          buffer.notify()
        }
        Thread.sleep(random.nextInt(500))
      }
    })

    val producer = new Thread(() => {
      val random = new Random(System.nanoTime())
      var counter = 0
      while (true) {
        buffer.synchronized {
          if (buffer.size == containerCapacity) {
            println("[producer] buffer full, waiting...")
            buffer.wait()
          }
          println(s"[producer] Producing $counter")
          buffer.enqueue(counter)
          counter += 1
          buffer.notify()
        }
        Thread.sleep(random.nextInt(500))
      }
    })

    consumer.start()
    producer.start()
  }
}

/*
  Version 4: Multiple producers and consumers.
  Uses notifyAll to prevent deadlocks.
  Demonstrates robust thread coordination for shared resources.
*/
object ProdConsV4 {

  /*
    Consumer thread that removes elements from buffer.
    Uses while-loop with wait to avoid spurious wakeups.
  */
  class Consumer(id: Int, buffer: mutable.Queue[Int]) extends Thread {
    override def run(): Unit = {
      val random = new Random(System.nanoTime())
      while (true) {
        buffer.synchronized {
          while (buffer.isEmpty) {
            println(s"[consumer $id] buffer empty, waiting...")
            buffer.wait()
          }
          val value = buffer.dequeue()
          println(s"[consumer $id] Consumed $value")
          buffer.notifyAll() // Wake all waiting threads
        }
        Thread.sleep(random.nextInt(500))
      }
    }
  }

  /*
    Producer thread that adds elements to buffer.
    Waits if buffer is full.
    Uses notifyAll to ensure consumers/producers are properly signaled.
  */
  class Producer(id: Int, buffer: mutable.Queue[Int], capacity: Int) extends Thread {
    override def run(): Unit = {
      val random = new Random(System.nanoTime())
      var count = 0
      while (true) {
        buffer.synchronized {
          while (buffer.size == capacity) {
            println(s"[producer $id] buffer full, waiting...")
            buffer.wait()
          }
          println(s"[producer $id] Producing $count")
          buffer.enqueue(count)
          count += 1
          buffer.notifyAll()
        }
        Thread.sleep(random.nextInt(500))
      }
    }
  }

  /*
    Starts specified number of producers and consumers.
    All share the same buffer.
  */
  def start(nProducers: Int, nConsumers: Int, containerCapacity: Int): Unit = {
    val buffer: mutable.Queue[Int] = new mutable.Queue[Int]
    val producers = (1 to nProducers).map(id => new Producer(id, buffer, containerCapacity))
    val consumers = (1 to nConsumers).map(id => new Consumer(id, buffer))

    producers.foreach(_.start())
    consumers.foreach(_.start())
  }
}
