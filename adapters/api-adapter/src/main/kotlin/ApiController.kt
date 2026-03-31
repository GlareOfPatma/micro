package org.example.api

import api.ApiController
import broker.MessageProducer
import org.apache.logging.log4j.message.Message
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/message")
class ApiController(
    private val messageProducer: MessageProducer<Message>,
): ApiController<Message> {

    @PostMapping
    override fun sendMessage(@RequestBody message: Message) {
        messageProducer.publish(message)
    }
}