fun main() {
    val t = true
    val f = false
    val poarta2 = LogicGateBuilder().twoInputBuilder(t,f)
    val poarta3 = LogicGateBuilder().threeInputBuilder(t,t,t)
    val poarta4= LogicGateBuilder().fourInputBuilder(t,t,t,f)
    val poarta8= LogicGateBuilder().eightInputBuilder(t,t,t,t,t,t,t,t)

    val inputs2 = poarta2.inputs()
    val inputs3 = poarta3.inputs()
    val inputs4 = poarta4.inputs()
    val inputs8 = poarta8.inputs()

    val poartaAND = AndGateFSM()
    val gate = LogicGate(poartaAND)

    var result = gate.result(inputs2)
    println("Rezultat poarta 2 intrari: $result")

    result = gate.result(inputs3)
    println("Rezultat poarta 3 intrari: $result")

    result = gate.result(inputs4)
    println("Rezultat poarta 4 intrari: $result")

    result = gate.result(inputs8)
    println("Rezultat poarta 8 intrari: $result")
}