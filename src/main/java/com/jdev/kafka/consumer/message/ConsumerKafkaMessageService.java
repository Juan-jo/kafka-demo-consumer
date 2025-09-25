package com.jdev.kafka.consumer.message;

import com.jdev.kafka.core.dto.MessageKafkaDTO;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;


@Service
public class ConsumerKafkaMessageService {

    @KafkaListener(
            topics = "EVENT_MESSAGES",
            containerFactory = "kafkaListenerContainerFactoryMessages")
    public void listen(MessageKafkaDTO message){

        System.out.printf(
                "Receive message in consumer: %s, payload: %s%n",
                message.getMessageId().toString(),
                message.getPayload());

    }
}
