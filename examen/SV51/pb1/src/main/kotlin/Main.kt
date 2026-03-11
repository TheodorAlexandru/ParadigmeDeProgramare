

fun main(){
    val A = 1.until(5).toList()
    val B = 5.until(8).toList()
    val AxB = A.flatMap { a-> B.map { b-> a to b }}
    val BuA  = A.union(B)
    val result = AxB.flatMap { axb -> BuA.map { bua -> axb to bua } }
    println(result)

}