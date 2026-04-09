package ru.luna.orders.domain

enum class OrderStates(val description: String) {
    CREATED("Создан"),
    PROCESSING("В процессе"),
    DELIVERED("Доставлен"),
}