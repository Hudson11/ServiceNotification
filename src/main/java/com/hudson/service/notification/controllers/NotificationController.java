package com.hudson.service.notification.controllers;

import com.hudson.service.notification.dtos.NotificationRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/notification")
public class NotificationController {

    private final Logger _logger = LoggerFactory.getLogger(NotificationController.class);

    @PostMapping
    public ResponseEntity<?> sendNotification(@RequestBody NotificationRequest notification) {
        _logger.info("Notification Started: {}", notification.toString());
        return ResponseEntity.ok().build();
    }
}
