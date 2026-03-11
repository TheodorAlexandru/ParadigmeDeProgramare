import java.time.LocalDateTime

class NoteManager
{
    private val notes = mutableListOf<Note>()

    fun loadNote(title: String)
    {
        for(note in notes)
            if(note.getTitle() == title)
            {
                println("Titlul notitei: "+note.getTitle())
                println("Continutul: "+note.getContent())
                println("Numele persoanei care l-a creat: "+note.getCreatedBy().getName())
                println("Data crearii: "+note.getCreationDate())
                println()
                return
            }
        println("Notita cu titlul ${title} nu exista")
    }

    fun listNotes()
    {
        if(notes.isEmpty()){
            println("Lista este goala")
            return
        }
        for(note in notes)
            {
                println("Titlul notitei: "+note.getTitle())
                println("Continutul: "+note.getContent())
                println("Numele persoanei care l-a creat: "+note.getCreatedBy().getName())
                println("Data crearii: "+note.getCreationDate())
                println()
            }
    }

    fun createNote(title: String, content: String, nume: User)
    {
        val note = Note(title,content,nume, LocalDateTime.now())
        notes.add(note)
    }

    fun deleteNote(title: String)
    {
        if(notes.isEmpty()) {
            println("Nu exista notite in lista")
            return
        }
        for(note in notes)
            if(note.getTitle() == title) {
                notes.remove(note)
                println("Notita a fost stearsa cu succes")
                return
            }
        println("Notita cu titlul ${title} nu exista in lista")
    }

}