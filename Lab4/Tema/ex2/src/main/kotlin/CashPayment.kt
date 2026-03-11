import java.lang.reflect.Method

class CashPayment (
    private var availableAmount: Double,
        ) : PaymentMethod
{
    override fun pay(fee: Double): Boolean
    {
        if(availableAmount-fee >= 0) {
            availableAmount-=fee
            return true
        }
        println("Fonduri insuficiente!")
        return false
    }

    fun getAvailableAmount(): Double
    {
        return availableAmount
    }

    override fun toString(): String
    {
        return "\nAvailable amount: "+getAvailableAmount()+
                "\n\tCASH PAYMENT"
    }

}