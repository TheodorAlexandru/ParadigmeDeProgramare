import java.time.LocalDate

fun main()
{
    val seat1 = Seat(2,3)
    val seat2 = Seat(3,4)
    val seat3 = Seat(2,4)
    val seat4= Seat(2,3)
    val hall1=Hall(1, mutableSetOf(seat1, seat2,seat3,seat4))

    hall1.occupySeat(2,3)
    hall1.occupySeat(3,4)
    hall1.occupySeat(2,4)
    hall1.occupySeat(2,3)

    val price: Double=20.4
    val availableAmount: Double= 52.42
    val cash =CashPayment(availableAmount)
    cash.pay(price)
    val ticket1=Ticket(hall1,seat1,cash,price)
    println(ticket1.toString())

    val availableAmountCard=150.24
    val bankAcc = BankAccount(availableAmountCard, "1234567890123456", LocalDate.of(2026,12,21),538,"Marcel Dima")
    val card = CardPayment(bankAcc)
    card.pay(price)
    val ticket2=Ticket(hall1,seat3,card,price)
    println(ticket2.toString())
}