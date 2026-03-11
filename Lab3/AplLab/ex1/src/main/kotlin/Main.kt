class Birth(val year: Int, val Month: Int, val Day: Int){
    override fun toString() : String{
        return "($Day.$Month.$year)"
    }
}

class Contact(val Name: String, var Phone: String, val BirthDate: Birth) {
    fun print() {
        println("Name: $Name, Mobile: $Phone, Date: $BirthDate")
    }

    fun CautareNume(nume: String) {
        if (nume == Name)
            print();
    }

    fun CautareNumar(numar: String) {
        if (numar == Phone)
            print();
    }

    fun ActualizareNumar(numar: String, nume: String) {
        if(nume==Name)
            Phone=numar;
    }

}

    fun main(args: Array<String>) {
        val agenda = mutableListOf<Contact>()

        agenda.add(Contact("Mihai", "0744321987", Birth(1900, 11, 25)))
        agenda += Contact("George", "0761332100", Birth(2002, 3, 14))
        agenda += Contact("Liviu", "0231450211", Birth(1999, 7, 30))
        agenda += Contact("Popescu", "0211342787", Birth(1955, 5, 12))
        for (persoana in agenda) {
            persoana.print()
        }
        println()
        println("Afisare dupa cautarea numelui si a numarului: ")
        for(persoana in agenda)
        {
            persoana.CautareNumar("0231450211")
            persoana.CautareNume("Mihai")
            persoana.ActualizareNumar("0787240285", "Popescu")
        }
        println()
        println("Afisare dupa actualizare numar")
        for (persoana in agenda) {
            persoana.print()
        }

//        println("Agenda dupa eliminare contact [George]:")
//        agenda.removeAt(1)
//        for (persoana in agenda) {
//            persoana.print()
//        }
//        agenda.remove(Contact("Liviu", "0231450211", Birth(1999, 7, 30)))
//        println("Agenda dupa eliminare contact [Liviu]:")
//        agenda.removeAt(1)
//        for (persoana in agenda) {
//            persoana.print()
//        }
    }

