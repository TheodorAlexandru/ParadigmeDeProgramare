package chain

class CEOHandler(var next1: Handler? = null, var next2: Handler? = null): Handler {
    override fun handleRequest(forwardDirection: String, messageToBeProcessed: String) {
        val mesaj=messageToBeProcessed.substringAfter(".")
        val prioritate=messageToBeProcessed.substringBefore(".")
        when(forwardDirection) {
            "right_up"->
                if(prioritate.equals("1"))
                    println("Sunt CEO1 si procesez mesajul primit: $mesaj")

                else
                    next1?.handleRequest("right_up", messageToBeProcessed)

            "right_down"->
                if(prioritate.equals("1"))
                    println("Sunt CEO2 si procesez mesajul primit: $mesaj")
                else
                    next2?.handleRequest("right_down", messageToBeProcessed)
            "down"-> {
                println("CEO da mesajul mai departe pe lantul inferior")
                next2?.handleRequest("right_down",messageToBeProcessed)
            }
            "up"-> {
                println("CEO da mesajul mai departe pe lantul superior")
                next1?.handleRequest("right_up", messageToBeProcessed)
            }
        }
    }

    override fun setHandlers(next1: Handler?, next2: Handler?) {
        this.next1=next1
        this.next2=next2
    }
}