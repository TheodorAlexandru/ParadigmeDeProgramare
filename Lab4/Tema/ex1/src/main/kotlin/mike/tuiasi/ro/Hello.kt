package mike.tuiasi.ro



fun main() {
    val jsonUrl = "https://mike.tuiasi.ro/data.json"
    val xmlUrl = "https://mike.tuiasi.ro/data.xml"
    val yamlUrl = "https://mike.tuiasi.ro/data.yaml"

    // Crawler pentru JSON
    val jsonCrawler = Crawler(jsonUrl)
    val jsonData = jsonCrawler.processContent("json")
    println("JSON Data: $jsonData")

    // Crawler pentru XML
    val xmlCrawler = Crawler(xmlUrl)
    val xmlData = xmlCrawler.processContent("xml")
    println("XML Data: $xmlData")

    // Crawler pentru YAML
    val yamlCrawler = Crawler(yamlUrl)
    val yamlData = yamlCrawler.processContent("yaml")
    println("YAML Data: $yamlData")
}

