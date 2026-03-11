package mike.tuiasi.ro
import com.fasterxml.jackson.databind.ObjectMapper

class JsonParser : Parser {
    private val objectMapper = ObjectMapper()
    override fun parse(text: String): Map<String, Any> {
        return objectMapper.readValue(text, Map::class.java) as Map<String, Any>
    }
}