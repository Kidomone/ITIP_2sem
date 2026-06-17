package org.example.service;

import java.util.Map;

import org.springframework.stereotype.Component;

@Component
public class NotificationManager {

    private final Map<String, MessageService> servicesMap;

    public NotificationManager(Map<String, MessageService> servicesMap) {
        this.servicesMap = servicesMap;
    }

    public void notify(String message, String recipient, String serviceType) {
        MessageService service = servicesMap.get(serviceType);
        if (service != null) {
            service.sendMessage(message, recipient);
        } else {
            System.out.println("Сервис " + serviceType + " не найден!");
        }
    }
}