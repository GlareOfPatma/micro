package broker

interface MessageProducer<T> {
    fun publish(message:T)
}