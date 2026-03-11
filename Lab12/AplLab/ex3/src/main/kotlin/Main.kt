fun <K, V> Map<K,V>.change() : Map <V, K> {
    return this.map { it.value to it.key }.toMap()
}

fun main(){
    val map = mapOf(1 to "abc", 2 to "def", 3 to "ghi")
    val invertedMap = map.change()
    println(invertedMap)
}