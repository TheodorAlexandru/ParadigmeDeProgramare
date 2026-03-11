open class Om (private val nume: String, private val mancare: String, private val bautura: String, private val danseaza: String, val gender: String){
    open fun afisareActivitate(){
        println(nume + " mananca " + mancare +", bea " + bautura + " si danseaza " + danseaza)
    }
}

class Barbat(nume: String, mancare: String, bautura: String, danseaza: String) : Om(nume, mancare, bautura, danseaza, "barbat"){
    override fun afisareActivitate() {
        super.afisareActivitate()
    }
}

class Femeie(nume: String, mancare: String, bautura: String, danseaza: String) : Om(nume, mancare, bautura, danseaza, "femeie"){
    override fun afisareActivitate() {
        super.afisareActivitate()
    }
}

fun cePoateFace(grup: List<Om>, gender: String){
    for (persoana in grup)
        if(persoana.gender.equals(gender))
            persoana.afisareActivitate()
}

fun main(){
    val o1 = Barbat("Ion", "mere", "vin", "cu femei")
    val o2 = Barbat("Marcel", "pere", "vodca", "cu sefii")
    val o3 = Femeie("Maria", "gutui", "apa", "cu barbati")
    val grup = mutableListOf<Om>(o1,o2,o3)
    cePoateFace(grup, "femeie")
}

