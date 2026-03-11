import java.util.*
import java.io.*

fun main()
{
    val file= File("ebook.txt")
    val outputFile = File("output.txt")
    outputFile.writeText("")
    var text= file.readText()

    println("Optiuni: \n"+
            "1. Eliminarea spatiilor multiple. \n"+
            "2. Eliminarea salturilor la linie nouă multiple din text. \n"+
            "3. Detectarea  și  eliminarea  numărului  de  pagină. \n"+
            "4. Toate optiunile. \n"
    )
    val optiune=Scanner(System.`in`).nextInt()

    when (optiune){
        1 -> text = text.replace(Regex("[ ]+")," ")
        2 -> text = text.replace(Regex("[\n]+"),"\n")
        3 -> text = text.replace(Regex("[0-9]+"),"")
        4 -> {
            text = text.replace(Regex("[ ]+")," ")
            text = text.replace(Regex("[\n]+"),"\n")
            text = text.replace(Regex("[0-9]+"),"")
        }
    }
    outputFile.appendText(text)
}