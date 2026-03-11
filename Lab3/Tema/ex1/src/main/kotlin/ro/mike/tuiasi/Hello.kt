package ro.mike.tuiasi
import org.jsoup.Jsoup

class Item(val titlu: String, val link: String, val descriere: String, val dataPub: String)

fun main(args: Array<String>) {
    val listaIteme = mutableListOf<Item>()
    val site = Jsoup.connect("http://rss.cnn.com/rss/edition.rss").get()
    val toateItemele = site.select("item")
    for(dorinta in toateItemele)
    {
        val titlu = dorinta.select("title").text()
        val link = dorinta.select("link").text()
        val descriere = dorinta.select("description").text()
        val dataPublicarii = dorinta.select("pubDate").text()
        val aux = Item(titlu, link, descriere, dataPublicarii)
        listaIteme.add(aux)
    }
    listaIteme.forEach()
    {
        println("Titlu: ${it.titlu}")
        println("Link: ${it.link}")
        println("Descriere: ${it.descriere}")
        println("Data publicarii: ${it.dataPub}")
        println()
    }

}

