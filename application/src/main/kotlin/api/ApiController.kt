package api

interface ApiController<T> {
    fun sendMessage(message: T)
}