package dev.learning.spring.phase02.notification;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

@Service
@ConditionalOnProperty(prefix = "notification", name = "provider", havingValue = "email")
public class EmailNotificationService implements NotificationService {

    private static final Logger log = LoggerFactory.getLogger(EmailNotificationService.class);

    @Override
    public void send(String recipient, String subject, String message) {
        // Simulated email — no mail starter in this phase; focus is bean selection.
        log.info("[EMAIL] to={} | subject={} | message={}", recipient, subject, message);
    }
}
