package ro.mike.tuiasi


class Book
    (private var data: Content,
    private var price: Double
     )
{
    fun getName(): String{
        return data.getName()
    }

    fun getAuthor(): String{
        return data.getAuthor()
    }

    fun getPublisher():String
    {
        return data.getPublisher()
    }

    fun getContent():String
    {
        return data.getText()
    }

    fun getPrice(): Double
    {
        return price
    }


    fun hasAuthor(author: String): Boolean
    {
        if(data.getAuthor() == author)
            return true
        return false
    }

    fun hasTitle(title: String): Boolean
    {
        if(data.getName() == title)
            return true
        return false
    }

    fun isPublishedBy(publisher: String): Boolean
    {
        if(data.getPublisher() == publisher)
            return true
        return false
    }


    override fun toString(): String
    {
        return "\nTitle: "+getName()+
                "\nAuthor: "+getAuthor()+
                "\nContent: "+getContent()+
                "\nPublisher: "+getPublisher()+
                "\nPret: "+getPrice()
    }
}