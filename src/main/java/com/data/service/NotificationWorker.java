package com.data.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class NotificationWorker {

    private final RedisService redisService;

    public NotificationWorker(RedisService redisService) {
        this.redisService = redisService;
    }

    @Scheduled(fixedRate = 5000)
    public void processNotifications() {

        String msg = redisService.popFromQueue("notifications");

        if (msg != null) {
            System.out.println("Processing notification: " + msg);
        }
    }
}