// COMP2850 Portfolio: Week 3
// Functions for working with triangle geometry

//import kotlin.math.sqrt

//typealias Triangle = Triple<Double,Double,Double>

// Add isValidTriangle() and triangleArea() functions here
 

import kotlin.math.sqrt
typealias Triangle = Triple<Double, Double, Double>
fun isValidTriangle(t:Triangle):Boolean{
    val a = t.first
    val b = t.second
    val c = t.third

    return a > 0 && b > 0 && c > 0 &&
           a + b > c &&
           a + c > b &&
           b + c > a
}
fun triangleArea(t: Triangle):Double{
    require(isValidTriangle(t)) {"Invalid values, make sure the numbers form a triangle"}
    val a = t.first
    val b = t.second
    val c = t.third

    val s = (a + b + c) / 2.0
  

    return sqrt(s*(s-a)*(s-b)*(s-c))
}
fun main() {
    val triangle: Triangle = Triple(3.0, 4.0, 5.0)

    if (isValidTriangle(triangle)) {
        println("Area = ${triangleArea(triangle)}")
    } else {
        println("Invalid triangle")
    }
}