//utilizam File din Java.io pentru a deschide fisierul text
import java.io.File

fun GetUniqueWordCount(all_words : List<String>) : MutableMap<String, Int> {
    //functia pentru calculul cuvintelor unice
    val result = mutableMapOf<String, Int>()
    for (word in all_words)
        result[word]=result.getOrPut(word){0}+1
    return result
}

fun GetUniqueCharCount(all_chars : List<String>) : MutableMap<Char, Int> {
    //functia pentru calculul caracterelor unice
    val result = mutableMapOf<Char, Int>()
    for(char in all_chars)
    {
        val c = char[0];
        result[c] = result.getOrPut(c){0}+1
    }
    return result
}

fun SortByHitCount(items : MutableMap<Char, Int>, how: Boolean) : MutableMap<Int, Char>{
    //functia de sortare a caracterelor, dupa valoare (frecventa), atat crescator cat si descrescator, in functie de how
    val sortedList = if(how)
    {
        items.toList().sortedBy { it.second }
    }
    else
    {
        items.toList().sortedByDescending { it.second }
    }
    val result= mutableMapOf<Int,Char>()
    for((char,freq) in sortedList)
        result[freq]=char
    return result
}

//functia main()
fun main(args : Array<String>){
    //citim liniile din fisier
    val lines = File("Fisier.txt").reader().readText()
    //construim un array de cuvinte, seprand prin spatiu
    val words = lines.split(" ")

    //eliminam semnele de punctuatie de pe marginile cuvintelor
    val trim_words = mutableListOf<String>()
    words.forEach {
        val filter = it.trim(',','.','"','?', '!')
        trim_words += filter.lowercase()
    }
    println("\n")

    val wordFrequencies = GetUniqueWordCount(trim_words)
    println("Cuvintele unice si frecventele lor: ")
    for((word,count) in wordFrequencies)
        println("$word -> $count")

    //construim o lista cu toate caracterele folosite 'A..Z'
    val chars = mutableListOf<String>()
    trim_words.forEach {
        for (c in it){
            if (c in 'a'..'z' || c in 'A'..'Z') {
                chars += c.uppercase().toString()
            }
        }
    }
    println("\n")

    val charFrequencies=GetUniqueCharCount(chars)

    println("Caracterele unice si frecventele lor: ")
    for((char,count) in charFrequencies)
        println("$char -> $count")

    val sortareCrescatoare=SortByHitCount(charFrequencies, true)
    val sortareDescrescatoare=SortByHitCount(charFrequencies, false)

    println("Sortare crescatoare: ")
    for((freq,count) in sortareCrescatoare)
        println("$freq -> $count")

    println("Sortare descrescatoare: ")
    for((freq,count) in sortareDescrescatoare)
        println("$freq -> $count")

    //Pentru constructia histogramelor, R foloseste un mecanism prin care asociaza caracterelor unice, numarul total de aparitii (frecventa)
// 1. Construiti in Kotlin acelasi mecanism de masurare a frecventei elementelor unice si afisati cuvintele unice din trim_words
// 2. Construiti in Kotlin acelasi mecanism de masurare a frecventei elementelor unice si afisati caracterele unice din chars
// 3. Pentru frecventele caracterelor unice caclulate anterior si
//      A. Afisati perechile (frecventa -> Caracter) sortate crescator si descrescator
//      B. afisati graficele variatiei de frecventa sortate anterior crescator si descrescator si concatenati-le intr-un grafic de puncte


    //construim histograma pentru cuvinte
    RHistogram.BuildHistogram(trim_words.toTypedArray(), "Words", true)
    //construim histograma pentru caractere
    RHistogram.BuildHistogram(chars.toTypedArray(), "Chars", true)

    RHistogram.BuildHistogram((SortByHitCount(GetUniqueCharCount(chars),true).keys.toTypedArray().plus(SortByHitCount(GetUniqueCharCount(chars),false).keys.toTypedArray())),"GraficFrecvente",false)
}
