package AdvancedScala3.fp

object FunctionalCollection {
  
  
  // sets are functions A => Boolean
  val aSet : Set[String] = Set ("I", "love", "Scala")
  val setContainsScala = aSet.contains("Scala")

  // Seq are functions int => A
  // Seq extends PartialFunction[Int, A]
  val aSeq=Seq(1,2,3,4)
  val anElement = aSeq(2) // 3
  val aNonExistingElement = aSeq(100) // throw an OOBException
  
  
  //Map
  val aPhoneBook:Map[String, Int]=Map(
    "Alice" -> 123445,
    "Bob" -> 2323
  )
  val alicesPhone = aPhoneBook("Alice")
  val danielPhone =aPhoneBook("danial") //throws a NoSuchElementException
  def main(args: Array[String]): Unit = {
    
  }
}
