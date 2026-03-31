package org.example.kafka.producer

import broker.MessageProducer
import org.apache.kafka.common.protocol.Message

class KafkaProducerImpl : MessageProducer<Message> {
    override fun publish(message: Message) {
        TODO("Not yet implemented")
    }
}