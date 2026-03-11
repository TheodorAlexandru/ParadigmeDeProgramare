import java.util.concurrent.*

fun main(){
    val v= arrayOf(4,7,10,14)
    val exec = Executors.newFixedThreadPool(4)
    repeat(4){ i->
        exec.execute {
            val n = v[i]
            val suma = suma(n)
            println("Threadul ${i+1} are suma $suma")
        }
    }
    exec.shutdown()
}

fun suma(n : Int) : Int{
    var suma = 0
    for(i in (0..n))
        suma += i
    return suma
}