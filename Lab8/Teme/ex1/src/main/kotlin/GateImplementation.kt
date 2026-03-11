interface GateImplementation {
    fun result(inputs: List<Boolean>): Boolean
}

class AndGateFSM : GateImplementation {
    override fun result(inputs: List<Boolean>): Boolean {
        var contor = true
        inputs.forEach(){
            contor = contor && it
            if(contor == false)
                return false
        }
        return true
    }
}

class LogicGate(private val gate: GateImplementation) {
    fun result(inputs: List<Boolean>): Boolean {
        return gate.result(inputs)
    }
}