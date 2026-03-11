import factory.*

fun main(args: Array<String>) {
    val factoryProducer = FactoryProducer()
    val eliteFactory = factoryProducer.getFactory("EliteFactory")
    val happyWorkerFactory = factoryProducer.getFactory("HappyWorkerFactory")

    val CEO1 = eliteFactory.getHandler("CEO")
    val CEO2 = eliteFactory.getHandler("CEO")

    val Manager1 = eliteFactory.getHandler("Manager")
    val Manager2 = eliteFactory.getHandler("Manager")

    val Executive1 = eliteFactory.getHandler("Executive")
    val Executive2 = eliteFactory.getHandler("Executive")

    val HappyWorker1 = happyWorkerFactory.getHandler("HappyWorker")
    val HappyWorker2 = happyWorkerFactory.getHandler("HappyWorker")

    CEO1.setHandlers(Executive1, CEO2)
    Executive1.setHandlers(Manager1, CEO2)
    Manager1.setHandlers(HappyWorker1, Manager2)
    HappyWorker1.setHandlers(Manager1, HappyWorker2)


    CEO1.handleRequest("up","2.Mesaj menit pentru executiv")
    println()

    Executive1.handleRequest("down","1.Mesaj menit pentru CEO")
    println()

    Manager1.handleRequest("up","4.Mesaj menit pentru HappyWorker1")
    println()

    HappyWorker1.handleRequest("down", "4.Mesaj menit pentru HappyWorker2")
}