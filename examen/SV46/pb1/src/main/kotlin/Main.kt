fun main(){
    val A = 1.until(5).toList()
    val B = 3.until(7).toList()
    val AxB = A.flatMap { a-> B.map { b -> a to b } }
    val BxA = B.flatMap { b-> A.map { a-> b to a } }
    println(BxA)
    println(AxB)
    val rez = AxB.intersect(BxA)
    println(rez)
}