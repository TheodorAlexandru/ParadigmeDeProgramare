import kotlin.math.sqrt
import kotlin.properties.Delegates
var myIntPrime:Int by Delegates.vetoable(2) {
        property, oldValue, newValue ->
    println("${property.name} $oldValue -> $newValue")
    newValue.isPrime()
}

fun Int.isPrime() : Boolean {
    if ( this <= 1)
        return false
    for(i in 2 until this)
        if (this % i == 0)
            return false
    return true
}

fun main() {
    myIntPrime = 22
    myIntPrime = 21
    myIntPrime = 23
    println("myIntPrime:$myIntPrime")
}