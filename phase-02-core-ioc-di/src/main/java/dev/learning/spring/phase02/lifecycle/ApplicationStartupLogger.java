package dev.learning.spring.phase02.lifecycle;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

/**
 * Fires after the context is refreshed and ApplicationRunner beans have run
 * (for example, the dev technician seed). Contrast with BeanFactoryPostProcessor,
 * which runs much earlier — before most beans exist.
 */
@Component
public class ApplicationStartupLogger {

    private static final Logger log = LoggerFactory.getLogger(ApplicationStartupLogger.class);

    private final Environment environment;

    public ApplicationStartupLogger(Environment environment) {
        this.environment = environment;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void onApplicationReady(ApplicationReadyEvent event) {
        String[] profiles = environment.getActiveProfiles();
        String profileLabel = profiles.length == 0 ? "default" : String.join(",", profiles);
        int beanDefinitions = event.getApplicationContext().getBeanDefinitionCount();
        log.info("Application ready | profiles={} | beanDefinitions={}", profileLabel, beanDefinitions);
    }
}
