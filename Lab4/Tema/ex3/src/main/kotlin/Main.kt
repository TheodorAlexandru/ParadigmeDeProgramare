import java.time.LocalDateTime
import java.util.*

fun main() {
    val input = Scanner(System.`in`)
    println("Introduceti numele utilizatorului: ")
    val user = User(input.nextLine())
    val manager= NoteManager()
    println("Meniu:\n"+
            "0. Iesire din program.\n"+
            "1. Afisati notita dupa nume.\n"+
            "2.Afisati toate notitele existente.\n"+
            "3. Creaza o noua notita. \n"+
            "4. Sterge o notita dupa nume. \n"
    )
    while(true)
    {
        println("Introduceti optiunea: ")
        when(input.nextLine())
        {
             "0"-> return
             "1"-> {
                 println("Introduceti numele notitei pe care vreti sa o afisati: ")
                 val titlu = input.nextLine()
                 manager.loadNote(titlu)
             }
            "2"->{manager.listNotes()}
            "3"->{
                println("Introduceti numele notitei pe care vreti sa o creati: ")
                val titlu = input.nextLine()
                println("Introduceti continutul notitei pe care vreti sa o creati: ")
                val content = input.nextLine()
                manager.createNote(titlu,content,user)
            }
            "4"->{
                println("Introduceti numele notitei pe care vreti sa o stergeti: ")
                val titlu = input.nextLine()
                manager.deleteNote(titlu)
            }
            else -> println("Optiune invalida")
        }
    }
}