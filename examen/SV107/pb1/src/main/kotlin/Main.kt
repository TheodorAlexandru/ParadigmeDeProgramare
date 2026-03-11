class Barrier(){
    private val lock = java.lang.Object()
    fun asteapta(){
        synchronized(lock){
            lock.wait()
        }
    }

    fun notifica(){
        synchronized(lock){
            lock.notify()
        }
    }

    fun notificaPeToti(){
        synchronized(lock){
            lock.notifyAll()
        }
    }
}


class Suma(val hm : HashMap<Int, Int>, val bariera: Barrier) : Runnable {
    override fun run() {
        bariera.asteapta()
        var s = 0
        s = hm.values.sum()
    }
}

class Suma1(val hm : HashMap<Int, Int>, val bariera: Barrier) : Runnable {
    override fun run() {
        var s = 0
        s = hm.values.sum()
        print(s)
        bariera.notifica()
    }
}

fun main(){
    val bariera = Barrier()
    var hm = HashMap<Int, Int>()
    hm.put(1, 2)
    hm.put(2, 3)
    hm.put(3, 4)
    var t1 = Thread(Suma(hm, bariera))
    var t2 = Thread(Suma1(hm, bariera))
    t1.start()
    t2.start()
    bariera.notificaPeToti()
}