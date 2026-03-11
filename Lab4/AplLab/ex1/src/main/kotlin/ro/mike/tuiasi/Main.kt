package ro.mike.tuiasi

fun main() {
    val content1 = Content("Ion Creanga","Salut Kotlin","Harap-Alb","TVR")
    val content2 = Content("Mihai Eminescu","Lacul albastru","Somnoroase pasarele","BZI")
    val content3 = Content("Theo","Ceva aici","Car cu boi","EU")
    val content4 = Content("Theo","Merg la facultate","Nu vreau","ASFW")
    val content5 = Content("Ion Creanga","Am ajuns aici","Amintiri din copilarie","Polirom")
    val content6 = Content("Mihai Eminescu","Merg la mare","Luceafarul","BZI")

    val book1 = Book(content1, 22.2)
    val book2 = Book(content2, 12.69)
    val book3 = Book(content3, 81.2)
    val book4 = Book(content4,27.69)
    val book5 = Book(content5,24.62)
    val book6 = Book(content6,82.52)

    val library = Library(mutableSetOf(book1, book2, book3, book4, book5, book6))
    library.addBook(book1)
    library.addBook(book2)
    library.addBook(book3)
    library.addBook(book4)
    library.addBook(book5)
    library.addBook(book6)

    val findBooksByAuthor = library.findAllByAuthor("Theo")
    println("Cartile scrise de Theo: ")
    findBooksByAuthor.forEach(){
        println(it.toString())
    }
    println()

    val findBooksByName = library.findAllByName("Amintiri din copilarie")
    println("Cartile cu titlul Amintiri din copilarie: ")
    findBooksByName.forEach()
    {
        println(it.toString())
    }
    println()

    val findBooksByPublisher = library.findAllByPublisher("BZI")
    println("Cartile publicate de BZI: ")
    findBooksByPublisher.forEach()
    {
        println(it.toString())
    }
    println()

    val lIbraryPrinter = LIbraryPrinter()

    lIbraryPrinter.PrintBooksRaw(findBooksByAuthor)
    lIbraryPrinter.HTMLPrinter(findBooksByAuthor)
    lIbraryPrinter.JsonPrinter(findBooksByAuthor)

}
