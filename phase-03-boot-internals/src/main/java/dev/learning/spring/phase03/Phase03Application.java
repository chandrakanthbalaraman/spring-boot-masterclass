package dev.learning.spring.phase03;

import org.springframework.boot.Banner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Phase03Application {

    public static void main(String[] args) {

        SpringApplication application = new SpringApplication(Phase03Application.class);
        application.setBannerMode(Banner.Mode.CONSOLE);
        application.run(args);
    }

}
