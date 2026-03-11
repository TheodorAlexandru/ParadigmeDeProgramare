import java.io.File
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

data class HistoryLogRecord(
    val time: LocalDateTime,
    val command: String,
    val requestedBy: String,
    val action: String,
    val endDate: LocalDateTime
) : Comparable<HistoryLogRecord>
{
    override fun compareTo(other: HistoryLogRecord): Int = this.time.compareTo(other.time)
}

fun <T : Comparable<T>>max(first: T, second: T): T {
    val k = first.compareTo(second)
    return if (k <= 0) first else second
}

fun <T: HistoryLogRecord> replace(old: T, new: T, map: MutableMap<LocalDateTime,T>)
{
    var contor:Int? = 0
    for(key in map.keys)
        if(key==old.time) {
            map[key] = new
            contor=1
        }
    if(contor == 0)
        println("nu se poate schimba log-ul")
}

fun main(){
    val filePath="/var/log/apt/history.log"
    val lines=File(filePath).readLines().takeLast(50)
    val dataFormatata = DateTimeFormatter.ofPattern("yyyy-MM-dd  HH:mm:ss")
    val logs = mutableMapOf<LocalDateTime,HistoryLogRecord>()

    var currentTime: LocalDateTime? = null
    var currentCommand: String? = null
    var currentRequestedBy: String? = null
    var currentAction: String? = null
    var currentEndDate: LocalDateTime? = null
    val logsList= mutableListOf<HistoryLogRecord>()

    for(line in lines)
    {
        when{
            line.startsWith("Start-Date:") ->
            {
                val data = line.substringAfter("Start-Date:").trim()
                currentTime = LocalDateTime.parse(data,dataFormatata)
            }
            line.startsWith("Commandline:") ->
                currentCommand = line.substringAfter("Commandline:").trim()

                line.startsWith("Requested-By:") ->
                    currentRequestedBy = line.substringAfter("Requested-By:").trim()
                line.contains(":") && !line.startsWith("Start-Date:") && !line.startsWith("Commandline:") && !line.startsWith("Requested-By:") && !line.startsWith("End-Date:") ->
            {
                val parti = line.split(":",limit = 2)
                currentAction=parti[1].trim()
            }
            line.startsWith("End-Date:") ->
            {
                val data = line.substringAfter("End-Date:").trim()

                currentEndDate = LocalDateTime.parse(data,dataFormatata)

                if(currentTime != null && currentCommand != null && currentRequestedBy != null && currentAction != null && currentEndDate != null) {
                    logs[currentTime] = HistoryLogRecord(currentTime, currentCommand, currentRequestedBy, currentAction, currentEndDate)
                    logsList.add(HistoryLogRecord(currentTime, currentCommand, currentRequestedBy, currentAction, currentEndDate))
                    currentAction = null
                    currentCommand = null
                    currentTime = null
                    currentEndDate = null
                    currentRequestedBy = null
                }
                else
                {
                    println("Nu se intra in if! Valorile sunt: ")
                    println(currentTime)
                    println(currentAction)
                    println(currentCommand)
                    println(currentRequestedBy)
                    println(currentEndDate)
                }
                if(logs.size >=50)
                    break
            }
        }
    }
    var max=max(logsList[2],logsList[0])
    println("Maximul dintre doua loguri este: ${max.time}")
    logs.forEach{ (date, record) ->
        println("Time: ${date.toString().replace("T", " ")}; Command: ${record.command}; RequestedBy: ${record.requestedBy}; Action: ${record.action}; EndDate: ${record.endDate.toString().replace("T", " ")}")
    }
    replace(logsList[0],HistoryLogRecord(LocalDateTime.of(2025,4,3,5,22,25),"apt install git", "user", "install git", LocalDateTime.of(2025,4,3,7,44,12)),logs)
    println()
    println("Logurile dupa schimbare: ")
    logs.forEach{ (date, record) ->
        println("Time: ${date.toString().replace("T", " ")}; Command: ${record.command}; RequestedBy: ${record.requestedBy}; Action: ${record.action}; EndDate: ${record.endDate.toString().replace("T", " ")}")
    }
}