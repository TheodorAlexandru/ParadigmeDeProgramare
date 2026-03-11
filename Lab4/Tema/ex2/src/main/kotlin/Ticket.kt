class Ticket
    (
        val hall: Hall,
        val seat: Seat,
        val paymentMethod: PaymentMethod,
        val price: Double
        )
{
        fun purchase() : Boolean
        {
            return paymentMethod.pay(price)
        }

        override fun toString(): String
        {
            return  "\nTICKET:"+
                    "\nHall nr: " +hall.getHallNumber()+
                    "\nRow: "+ seat.getRow()+
                    "\nNumber: "+ seat.getNumber()+
                     paymentMethod.toString()+
                    "\nTicket price: "+price
        }
}