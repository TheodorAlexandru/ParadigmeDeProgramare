fun main(){
    println("Introduceti String-ul dorit: ")
    var input = readLine() ?: ""
    val rez =input.asSequence().distinct().joinToString("")
    println(rez)
}