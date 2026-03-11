package ro.mike.tuiasi

class LIbraryPrinter : Printer {
    override fun PrintBooksRaw(Books: Set<Book>)
    {
        println("\nPrint books raw: \n")
        Books.forEach()
        {
            println("Author: "+it.getAuthor())
            println("Title: "+it.getName())
            println("Publisher: "+it.getPublisher())
            println("Text: "+it.getContent())
            println("Pret: "+it.getPrice())
            println()
        }
    }

    override fun HTMLPrinter(Books: Set<Book>) {
        println("\nPrint books HTML: \n")
        println("</html>")
        println("\t<head><title>Carti</title></head>")
        println("\t<body>")
        println("\t\t<h1>Carti</h1>")
        println("\t\t<ul>")
        Books.forEach{
            println("\t\t\t<li>${it.getName()} scrisa de ${it.getAuthor()}, publicata de ${it.getPublisher()} care are textul ${it.getContent()} si pretul ${it.getPrice()} lei. </li>")
        }
        println("\t\t</ul>")
        println("\t</body>")
        println("</html>")
    }

    override fun JsonPrinter(Books: Set<Book>) {
        val jsonBooks = mutableListOf<String>()
        println("\nPrint books Json: \n")
        Books.forEach(){
            jsonBooks.add(
                """
                {
                    "Nume": "${it.getName()}",
                    "Autor": "${it.getAuthor()}",
                    "Publicatie": "${it.getPublisher()}",
                    "Text": ${it.getContent()}
                    "Pret": ${it.getPrice()}
                }
                """.trimIndent()
            )
        }
        println("[${jsonBooks.joinToString(",")}]")
    }
}