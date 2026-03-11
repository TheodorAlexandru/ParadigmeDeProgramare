import java.time.LocalDateTime

class Note
    (
    private val title: String,
    private val content: String,
    private val createdBy: User,
    private val creationDate: LocalDateTime
            )
{
        fun getTitle(): String
        {
            return title
        }

    fun getContent(): String
    {
        return content
    }

    fun getCreatedBy(): User
    {
        return createdBy
    }

    fun getCreationDate(): LocalDateTime
    {
        return creationDate
    }

}