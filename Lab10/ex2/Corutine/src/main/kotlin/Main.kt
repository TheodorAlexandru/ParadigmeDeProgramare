import kotlinx.coroutines.*
import kotlinx.coroutines.channels.Channel

fun main() = runBlocking {
    val v = arrayOf(5,1,3,2)
    val alpha = 4

    val channel = Channel<Array<Int>>()

    val c1 = launch {
        val temp = v.map { it *alpha }.toTypedArray()
        channel.send(temp)
    }

    val c2 = launch {
        val temp1 = channel.receive()
        temp1.sort()
        channel.send(temp1)
    }

    val c3 = launch {
        val temp2 = channel.receive()
        println("Vectorul:")
        temp2.forEach {
            print("$it ")
        }
        channel.close()
    }

    joinAll(c1,c2,c3)
}