package dev.learning.spring.phase02.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import dev.learning.spring.phase02.entity.TechnicianEntity;
import dev.learning.spring.phase02.repository.TechnicianRepository;

@Configuration(proxyBeanMethods = false)
@Profile("dev")
public class DevelopmentConfiguration {

    private static final Logger log = LoggerFactory.getLogger(DevelopmentConfiguration.class);

    @Bean
    ApplicationRunner seedDevTechnicians(TechnicianRepository technicianRepository) {
        return args -> {
            log.info("DEV profile active — seeding sample technicians");
            technicianRepository.save(TechnicianEntity.builder()
                .id("tech-dev-1")
                .name("Alex Rivera")
                .build());
            technicianRepository.save(TechnicianEntity.builder()
                .id("tech-dev-2")
                .name("Jordan Lee")
                .build());
        };
    }
}
