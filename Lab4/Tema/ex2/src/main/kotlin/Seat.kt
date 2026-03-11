class Seat
    (private val row: Int,
     private val number: Int,
     var isAvailable: Boolean=true
    )
{
        fun getIsAvailable(): Boolean
        {
            return isAvailable
        }

    fun getRow(): Int
    {
        return row
    }

    fun getNumber(): Int
    {
        return number
    }

}