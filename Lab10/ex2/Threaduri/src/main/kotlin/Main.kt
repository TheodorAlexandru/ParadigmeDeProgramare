import java.util.concurrent.*

fun main(){
    val v = arrayOf(5, 1, 3, 2)
    val alpha = 4

    val latch1 = CountDownLatch(1)
    val latch2 = CountDownLatch(1)

    val exec = Executors.newFixedThreadPool(3)
    val t1 = Runnable {
        for(i in v.indices)
            v[i] = v[i] * alpha
        latch1.countDown()
    }

    val t2 = Runnable{
        latch1.await()
        v.sort()
        latch2.countDown()
    }

    val t3 = Runnable{
        latch2.await()
        println("Vector final: ")
        for(i in v.indices)
            print("${v[i]} ")
    }

    exec.execute(t1)
    exec.execute(t2)
    exec.execute(t3)

    exec.shutdown()
}