package dev.learning.spring.phase02.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration(proxyBeanMethods = false)
@Profile("prod")
public class ProductionConfiguration {

    private static final Logger log = LoggerFactory.getLogger(ProductionConfiguration.class);

    @Bean
    ApplicationRunner productionStartupCheck() {
        return args -> {
            // TODO: decide what production must enforce at startup.
            // Examples: require notification.provider=email, refuse empty secrets,
            // or log a clear "PRODUCTION mode" banner with no seed data.
            log.info("PROD profile active — sample seed data is disabled");
        };
    }
}
