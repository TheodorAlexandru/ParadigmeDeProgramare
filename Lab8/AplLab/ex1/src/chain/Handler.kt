package chain

interface Handler {
    fun handleRequest(forwardDirection: String, messageToBeProcessed: String)
    fun setHandlers(next1: Handler?, next2: Handler?)
}