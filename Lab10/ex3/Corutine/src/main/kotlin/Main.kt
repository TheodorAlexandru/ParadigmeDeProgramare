import kotlinx.coroutines.*
import kotlinx.coroutines.channels.Channel

fun main() = runBlocking<Unit>{
    val v = listOf(4, 7, 10, 14)
        val channel = Channel<Int>(4)
        v.forEach {
            channel.send(it)
        }
        repeat(4) { i ->
            launch {
                val n = v[i]
                val sum = suma(n)
                println("Corutina ${i+1} are suma: $sum")
            }
        }
        channel.close()
}

fun suma(n: Int) : Int
{
    var sum = 0
    for (i in (0..n)){
        sum += i
    }
    return sum
}