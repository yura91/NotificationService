package com.example.notificationservice.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaDltConsumer {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public KafkaDltConsumer(KafkaTemplate<String, String> kafkaTemplate, ObjectMapper objectMapper) {
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
    }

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

        String message = new String(record.value());

        try {
            objectMapper.readTree(message);

            kafkaTemplate.send("orders", record.key(), message);

            System.out.println("Message sent back to orders topic!");

        } catch (Exception e) {
            System.out.println("Invalid JSON. Message will not be retried.");
        }
    }
}