fun main(args: Array<String>) {
    val sir: String = "1.mesajul preluat .de CEO"
    val prioritate = sir.substringBefore(".")
    val mesaj = sir.substringAfter(".")
    println(prioritate)
    println(mesaj)
    if(prioritate.equals("1"))
        println("aaa")
}