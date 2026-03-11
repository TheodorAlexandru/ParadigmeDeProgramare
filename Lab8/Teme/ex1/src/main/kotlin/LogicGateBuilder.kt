class LogicGateBuilder {
    private val inputs = mutableListOf<Boolean>()

    fun inputs() : List<Boolean>{
        return inputs
    }

    fun twoInputBuilder(a: Boolean, b: Boolean) : LogicGateBuilder {
        inputs.add(a)
        inputs.add(b)
        return this
    }

    fun threeInputBuilder(a: Boolean, b: Boolean, c: Boolean) : LogicGateBuilder {
        inputs.add(a)
        inputs.add(b)
        inputs.add(c)
        return this
    }

    fun fourInputBuilder(a: Boolean, b: Boolean, c: Boolean, d: Boolean) : LogicGateBuilder {
        inputs.add(a)
        inputs.add(b)
        inputs.add(c)
        inputs.add(d)
        return this
    }

    fun eightInputBuilder(a: Boolean, b: Boolean, c: Boolean, d: Boolean, e: Boolean, f: Boolean, g: Boolean, h: Boolean) : LogicGateBuilder {
        inputs.add(a)
        inputs.add(b)
        inputs.add(c)
        inputs.add(d)
        inputs.add(e)
        inputs.add(f)
        inputs.add(g)
        inputs.add(h)
        return this
    }
}