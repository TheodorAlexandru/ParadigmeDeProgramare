import java.io.File
import java.time.LocalDateTime

//design pattern OBSERVER
data class User(val username: String, val password: String)

interface Observer{
    fun update(product: String, price: Double, discount: Double, finalPrice: Double)
}
interface Subject{
    fun addObserver(observer: Observer)
    fun removeObserver(observer: Observer)
    fun notifyObservers(product: String, price: Double, discount: Double, finalPrice: Double)
}

class Calculator:Subject{
    private val observers = mutableListOf<Observer>()

    override fun addObserver(observer: Observer) {
        observers.add(observer)
    }

    override fun removeObserver(observer: Observer) {
        observers.remove(observer)
    }

    override fun notifyObservers(product: String, price: Double, discount: Double, finalPrice: Double) {
        for (observer in observers)
            observer.update(product, price, discount, finalPrice)
    }

    fun applyDiscount(product: String, price: Double, discount: Double):Double{
        val finalPrice = price - (price * discount/100)
        notifyObservers(product, price, discount, finalPrice)
        return finalPrice
    }
}

class Logger(private val user: User): Observer{
    private val file = File("log.txt")

    override fun update(product: String, price: Double, discount: Double, finalPrice: Double) {
        val time = LocalDateTime.now()
        val message = "[$time] ${user.username} - $product: preț inițial $price, reducere $discount%, preț final $finalPrice\n"
        file.appendText(message)
    }
}

//design pattern PROXY

interface Discount{
    fun makeDiscount(product: String, price: Double, discount: Double):Double
}

class DiscountService(private val calculator: Calculator):Discount
{
    override fun makeDiscount(product: String, price: Double, discount: Double):Double {
        return calculator.applyDiscount(product, price, discount)
    }
}

class ProxyDiscount(
    private val discountService: DiscountService,
    private val allowedUsers: List<User>,
    private val currentUser: User
): Discount
{
    override fun makeDiscount(product: String, price: Double, discount: Double): Double {
        if(allowedUsers.contains(currentUser))
            return discountService.makeDiscount(product, price, discount)
        else
        {
            println("Acces interzis pentru ${currentUser.username}")
            return price
        }
    }
}

fun main() {
    val user1 = User("Monica", "2517")
    val user2 = User("Theodor", "1982")
    val user3 = User("Vlad", "0000")
    val allowedUsers = listOf(user1, user2)

    val calculator = Calculator()
    val logger = Logger(user1)
    val logger2 = Logger(user2)
    calculator.addObserver(logger)
    calculator.addObserver(logger2)

    val discountService = DiscountService(calculator)
    val proxy = ProxyDiscount(discountService, allowedUsers, user1)

    val pretFinal = proxy.makeDiscount("Laptop", 3000.0, 15.0)

}