package mike.tuiasi.ro
import org.jsoup.Jsoup

class XmlParser : Parser {
    override fun parse(text: String): Map<String, Any> {
        val doc = Jsoup.parse(text, "", org.jsoup.parser.Parser.xmlParser())
        val result = mutableMapOf<String, Any>()
        doc.children().forEach { element ->
            result[element.tagName()] = element.text()
        }
        return result
    }
}