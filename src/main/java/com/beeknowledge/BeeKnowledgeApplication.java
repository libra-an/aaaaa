
package com.beeknowledge;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class BeeKnowledgeApplication {

    public static void main(String[] args) {
        SpringApplication.run(BeeKnowledgeApplication.class, args);
        System.out.println("Running...");
    }
}