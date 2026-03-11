import java.io.*

fun loadDictionary(filename: String): HashMap<String,String>
{
    val dictionar = hashMapOf<String,String>()
    val file=File(filename)
    if(file.exists())
    {file.forEachLine { line->
        val vecCuv=line.split(",")
        if(vecCuv.size==2)
            dictionar.put(vecCuv[0].trim(),vecCuv[1].trim())
    }
    }
    return dictionar
}

fun addWordToDictionary(cuvant: String, traducere: String, filename: String)
{
    val file=File(filename)
    file.appendText("\n$cuvant, $traducere")
}

fun main(args : Array<String>){
    val Dictionar=loadDictionary("dictionar.txt")
//    AdaugaDictionar(Dictionar, "yes", "da")
    val Poveste = "Once upon a time there was an old woman who loved baking gingerbread. She would bake gingerbread cookies, cakes, houses and gingerbread people, all decorated with chocolate and peppermint, caramel candies and colored ingredients."

    val words1 = Poveste.split(" ")

    println("Cuvintele din poveste [${words1.count()}]:")
    for (word in words1)
        print(word + " ")

    val words2 = mutableListOf<String>()
    for (word in words1){
        words2.add(word.trim(',','.'))
    }
    println("\n")
    var traducere : String?
    File("traducere.txt").printWriter().use{ out->
    println("Povestea tradusa ar suna cam asa:")
    for (item in words2) {
        if (Dictionar.contains(item))
            traducere=Dictionar[item]
        else
            traducere="[$item]"
        print("$traducere ")
        out.print("$traducere ")
    }
    }
    addWordToDictionary("nepot","nephew", "dictionar.txt")
}