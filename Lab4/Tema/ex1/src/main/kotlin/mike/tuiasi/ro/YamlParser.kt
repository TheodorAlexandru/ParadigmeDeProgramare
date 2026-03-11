package mike.tuiasi.ro

import org.yaml.snakeyaml.Yaml

class YamlParser : Parser {
    private val yaml = Yaml()
    override fun parse(text: String): Map<String, Any> {
        return yaml.load(text) as Map<String, Any>
    }
}