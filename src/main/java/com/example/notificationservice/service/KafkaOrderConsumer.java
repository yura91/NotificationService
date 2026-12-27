package com.example.notificationservice.service;

import com.example.notificationservice.entity.ProcessedEvent;
import com.example.notificationservice.event.OrderCreatedEvent;
import com.example.notificationservice.repository.ProcessedEventRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaOrderConsumer {
    private final ProcessedEventRepository processedEventRepository;

    public KafkaOrderConsumer(ProcessedEventRepository processedEventRepository) {
        this.processedEventRepository = processedEventRepository;
    }

    @KafkaListener(
            topics = "orders",
            groupId = "notifications"
    )
    public void handleOrderCreated(OrderCreatedEvent event) {

        if (processedEventRepository.existsById(event.getOrderId())) {
            System.out.println("Duplicate Kafka event detected. Skipping...");
            return;
        }

        System.out.println("================================");
        System.out.println("KAFKA: NEW ORDER RECEIVED!");
        System.out.println("Order ID: " + event.getOrderId());
        System.out.println("Product: " + event.getProduct());
        System.out.println("Quantity: " + event.getQuantity());
        System.out.println("Status: " + event.getStatus());
        System.out.println("Sending notification...");
        System.out.println("Notification sent!");
        System.out.println("================================");

        processedEventRepository.save(new ProcessedEvent(event.getOrderId()));
    }
}
