package dev.learning.spring.phase02.notification;

public interface NotificationService {

    void send(String recipient, String subject, String message);
}
