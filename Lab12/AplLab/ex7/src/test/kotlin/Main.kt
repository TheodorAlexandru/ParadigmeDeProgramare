fun countSameChar( str: String) : String {
    if( str.isEmpty() )
        return ""
    var newStr = StringBuilder()
    var count = 1
    for(i in 0 until str.length-1)
        if(str[i].equals(str[i+1])) {
            count++
            if(i == str.length-2) {
                newStr.append(str[i+1])
                newStr.append(count)
            }
        }
        else
        {
            if(count == 1)
                newStr.append(str[i])
           else
                {
                newStr.append(str[i])
                    newStr.append(count)
                }
            count = 1
            if(i == str.length-2) {
                newStr.append(str[i+1])
            }
        }
    return newStr.toString()
}

fun main(){
    println("introduceti string-ul: ")
    val str = readLine() ?: 0
    val rez = countSameChar(str.toString())
    println(rez)
}