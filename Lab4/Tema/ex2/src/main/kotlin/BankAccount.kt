import java.time.LocalDate

class BankAccount (
    private var availableAmount: Double,
    private var cardNumber: String,
    private var expirationDate: LocalDate,
    private var cvvCode: Int,
    private var userName: String
        )
{
    fun updateAmount(value: Double): Boolean
    {
        if(availableAmount<value)
        {
            println("\nFonduri insuficiente!")
            return false
        }
        else if(expirationDate.isBefore( LocalDate.now()))
        {
            println("\nCard expirat!")
            return false
        }
        println("\nOperatie executata cu succes!")
        availableAmount=availableAmount-value
        return true
    }
    fun getAvailableAmount(): Double
    {
        return availableAmount
    }
}

