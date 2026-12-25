package com.example.notificationservice.service;

import com.example.notificationservice.event.NotificationSentEvent;
import com.example.notificationservice.event.OrderCreatedEvent;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class NotificationConsumer {

    private final ObjectMapper objectMapper;
    private final NotificationEventPublisher eventPublisher;

    public NotificationConsumer(
            ObjectMapper objectMapper,
            NotificationEventPublisher eventPublisher
    ) {
        this.objectMapper = objectMapper;
        this.eventPublisher = eventPublisher;
    }

    @RabbitListener(
            queues = "notification.queue",
            containerFactory = "rabbitListenerContainerFactory"
    )
    public void handleOrderCreated(Message message) throws IOException {

        OrderCreatedEvent event = objectMapper.readValue(
                message.getBody(),
                OrderCreatedEvent.class
        );

        System.out.println("================================");
        System.out.println("NEW ORDER RECEIVED!");
        System.out.println("Order ID: " + event.getOrderId());
        System.out.println("Product: " + event.getProduct());
        System.out.println("Quantity: " + event.getQuantity());
        System.out.println("Status: " + event.getStatus());
        System.out.println("Sending notification...");
        System.out.println("Notification sent!");
        System.out.println("================================");

        NotificationSentEvent notificationEvent =
                new NotificationSentEvent(
                        event.getOrderId(),
                        "Notification sent successfully"
                );

        eventPublisher.publishNotificationSent(notificationEvent);

        System.out.println("Notification confirmation published!");
    }
}
