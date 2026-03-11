package ro.mike.tuiasi

interface Printer {
    fun PrintBooksRaw(Books: Set<Book>)
    fun HTMLPrinter(Books: Set<Book>)
    fun JsonPrinter(Books: Set<Book>)
}