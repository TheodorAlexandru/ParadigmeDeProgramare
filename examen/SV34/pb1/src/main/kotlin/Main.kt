import java.io.File

fun main(){
    val f = File("input.txt").readLines()
    for (list in f) {
        var a = list.split(" ")
        var cuvinte = a.filter { it.length >= 4 }
        cuvinte.forEach(){
            println(it.substring(2))
        }
    }
}