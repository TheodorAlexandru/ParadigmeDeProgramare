
fun List<Int>.duplicateElements(n : Int) : List<Int>{
    if (n == 0 || n == 1)
        return this
    var newList = mutableListOf<Int>()

    this.forEach(){
        for(i in 1 until n+1)
             newList.add(it)
    }
    return newList
}

fun main(){
    val list = listOf<Int>(1,2,3)
    println("Introduceti de cate ori sa se duplice elementele listei: ")
    val n = readLine()?.toIntOrNull() ?: 0
    val newlist = list.duplicateElements(n)
    println(newlist)
}