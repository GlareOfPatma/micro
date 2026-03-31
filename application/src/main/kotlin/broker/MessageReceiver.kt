package broker

interface MessageReceiver<T> {
    fun receiveMessage(message: T)
}