import java.text.DateFormat
import java.text.SimpleDateFormat
import java.util.*

fun String.toDate(formatter : DateFormat) : Date?
{
    return formatter.parse(this)
}


fun main()
{
    val date = "14-10-2003"
    val formatter = SimpleDateFormat("dd-MM-yyyy")
    val data_formatata = date.toDate(formatter)
    println(data_formatata)
}