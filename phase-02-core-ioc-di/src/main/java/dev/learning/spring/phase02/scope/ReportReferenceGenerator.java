package dev.learning.spring.phase02.scope;

import java.time.Instant;
import java.util.UUID;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/**
 * Prototype scope: a new instance each time the container is asked for this bean.
 * Inject ObjectProvider&lt;ReportReferenceGenerator&gt; into singletons — a plain field
 * injection would freeze the first instance for the life of the singleton.
 */
@Component
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class ReportReferenceGenerator {

    private final String reference;
    private final Instant createdAt;

    public ReportReferenceGenerator() {
        this.reference = "RPT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.createdAt = Instant.now();
    }

    public String getReference() {
        return reference;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
