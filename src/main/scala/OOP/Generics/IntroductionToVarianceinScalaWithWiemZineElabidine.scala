package OOP.Generics

/**
 *https://youtu.be/r8hbyakD2Uo?si=4W9GFrbzYBfxpj94
 *  Variance refers to the subtyping relationship between generics types.
 *
 *  Subtyping => means when one data type is related to another data type. like
 *
 * trait Ingredient
 * case object Tomato extends Ingredient
 * case object Potato extends Ingredient
 * case object Chili extends Ingredient
 *
 * tomato, potato, chili are the sub type of Ingredient
*/


trait Ingredient:
	def delicious : Boolean
case object Tomato extends Ingredient:
	override def delicious : Boolean = false
case object Potato extends Ingredient:
	override def delicious: Boolean = true
case object Chili extends Ingredient:
	override def delicious: Boolean = false

//def filterDelicious(ingredients: List[Ingredient]) : List[Ingredient] =  ingredients.filter(_.delicious)
//def filterDelicious(ingredients: List[A  <: Ingredient]): List[A  <: Ingredient] = ingredients.filter(_.delicious)

val chili:Chili.type =Chili
val ingredient:Ingredient=chili

val potato:Potato.type =Potato
val ingredient1:Ingredient=potato
//val tomato : Tomato.type = ingredient

/**
 * In type systems, subtyping is the “is-a” relationship between types:
 * like Any is a super type of everything and Nothing is a subtype of any type
*/

val a:Any = 1
val ingredientValue:Any=ingredient