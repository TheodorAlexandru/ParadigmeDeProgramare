package ro.mike.tuiasi

class Library(
    private var books: MutableSet<Book>
)
{
        fun getBooks():MutableSet<Book>{
            return books
        }

        fun addBook(book: Book)
        {
            books.add(book)
        }

        fun findAllByAuthor(authorSearched: String): MutableSet<Book>
        {
            val aux: MutableSet<Book> = mutableSetOf<Book>()
            for(book in books)
                if(book.getAuthor() == authorSearched)
                    aux.add(book)
            return aux

        }

        fun findAllByName(nameSearched: String): MutableSet<Book>
        {
            val aux: MutableSet<Book> = mutableSetOf<Book>()
            for(book in books)
                if(book.getName() == nameSearched)
                    aux.add(book)
            return aux
        }

        fun findAllByPublisher(publisherSearched: String): MutableSet<Book>
        {
            val aux: MutableSet<Book> = mutableSetOf<Book>()
            for(book in books)
                if(book.getPublisher() == publisherSearched)
                    aux.add(book)
            return aux
        }
}