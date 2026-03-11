package mike.tuiasi.ro
import khttp.get

class Crawler(private val url: String) {
    fun getResource(): String {
        val response = get(url)
        return response.text
    }

    fun processContent(contentType: String): Map<String, Any> {
        val content = getResource()
        val parser: Parser = when (contentType) {
            "json" -> JsonParser()
            "xml" -> XmlParser()
            "yaml" -> YamlParser()
            else -> throw IllegalArgumentException("Unsupported content type: $contentType")
        }
        return parser.parse(content)
    }
}