package org.example.service;

public class PushService implements MessageService {
    @Override
    public void sendMessage(String message, String recipient) {
        System.out.println("PUSH notification to " + recipient + ": " + message);
    }
}