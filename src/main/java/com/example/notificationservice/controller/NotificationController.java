package com.example.notificationservice.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    @PostMapping
    public ResponseEntity<String> sendNotification(
            @RequestBody String message
    ) {
        System.out.println("================================");
        System.out.println("HTTP NOTIFICATION RECEIVED!");
        System.out.println("Message: " + message);
        System.out.println("Notification sent!");
        System.out.println("================================");

        return ResponseEntity.ok("Notification sent successfully");
    }
}
