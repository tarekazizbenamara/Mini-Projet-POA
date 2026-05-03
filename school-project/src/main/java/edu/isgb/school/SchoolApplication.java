package edu.isgb.school;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point of the School Management Microservice.
 *
 * @SpringBootApplication enables:
 *   - @Configuration (Spring context)
 *   - @EnableAutoConfiguration (auto-wires JPA, web, etc.)
 *   - @ComponentScan (scans all packages under edu.isgb.school)
 */
@SpringBootApplication
public class SchoolApplication {

    public static void main(String[] args) {
        SpringApplication.run(SchoolApplication.class, args);
    }
}
