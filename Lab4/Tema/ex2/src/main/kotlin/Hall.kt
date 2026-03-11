class Hall
    (
    private val hallNumber: Int,
    private val seats: MutableSet<Seat>
            )
{

    fun occupySeat(rand: Int, nr: Int): Boolean {
        val seat = seats.find { it.getRow() == rand && it.getNumber() == nr }
        if(seat != null && seat.isAvailable==true)
        {
            seat.isAvailable = false
            println("Locul de pe randul $rand si numarul $nr s-a ocupat!")
            return true
        }
        else
        {
            println("Locul de pe randul $rand si numarul $nr este ocupat!")
            return false
        }
    }

    fun getHallNumber(): Int
    {
        return hallNumber
    }
}