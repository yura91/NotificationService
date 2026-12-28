package com.example.notificationservice.service;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaDltConsumer {

    @KafkaListener(
            topics = "orders.DLT",
            groupId = "notifications-dlt",
            containerFactory = "dltKafkaListenerContainerFactory"
    )
    public void handleFailedMessage(ConsumerRecord<String, byte[]> record) {

        System.out.println("================================");
        System.out.println("DLT MESSAGE RECEIVED!");
        System.out.println("Original message: " +
                new String(record.value()));
        System.out.println("================================");
    }
}
