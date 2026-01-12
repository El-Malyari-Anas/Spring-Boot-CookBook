package com.example.core;

import com.example.core.service.OrderService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CoreConceptsApplication {

    public static void main(String[] args) {
        SpringApplication.run(CoreConceptsApplication.class, args);
    }

    @Bean
    CommandLineRunner run(OrderService orderService) {
        return args -> {
            orderService.checkout();
        };
    }
}
