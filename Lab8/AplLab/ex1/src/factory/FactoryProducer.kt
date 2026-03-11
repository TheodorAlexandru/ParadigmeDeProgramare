package factory

class FactoryProducer {
    fun getFactory(choice: String): AbstractFactory {
        return when(choice)
        {
            "EliteFactory" -> EliteFactory()
            "HappyWorkerFactory" -> HappyWorkerFactory()
            else -> throw IllegalArgumentException("nu se poate crea fabrica")
        }
    }
}