package mike.tuiasi.ro

interface Parser {
    fun parse(text: String): Map<String, Any>
}