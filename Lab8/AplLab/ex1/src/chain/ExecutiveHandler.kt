package chain

class ExecutiveHandler(var next1: Handler? = null, var next2: Handler? = null): Handler {
    override fun handleRequest(forwardDirection: String, messageToBeProcessed: String) {
        val mesaj=messageToBeProcessed.substringAfter(".")
        val prioritate=messageToBeProcessed.substringBefore(".")
        if(prioritate.toInt() < 2)
        {
            println("Nu se poate trimite mesajul catre un handler mai sus in ierarhie")
            return
        }
        when(forwardDirection) {
            "right_up"->
                if(prioritate.equals("2")){
                    println("Sunt Executive1 si procesez mesajul primit: $mesaj")
                }
                else
                    next1?.handleRequest("right_up", messageToBeProcessed)
            "right_down"->
                if(prioritate.equals("2")){
                    println("Sunt Executive2 si procesez mesajul primit: $mesaj")
                }
                else
                    next2?.handleRequest("right_down", messageToBeProcessed)

            "down"->
            {
                println("Executive da mesajul mai departe pe lantul inferior")
                next2?.handleRequest("right_down",messageToBeProcessed)
            }

            "up"->
            {
                println("Executive da mesajul mai departe pe lantul superior")
                next1?.handleRequest("right_up",messageToBeProcessed)
            }
        }
    }

    override fun setHandlers(next1: Handler?, next2: Handler?) {
        this.next1=next1
        this.next2=next2
    }
}