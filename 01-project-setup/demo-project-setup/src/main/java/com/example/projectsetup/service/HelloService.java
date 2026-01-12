package com.example.projectsetup.service;

import org.springframework.stereotype.Service;

@Service
public class HelloService {

    public String getGreeting() {
        return "Hello from the Service Layer! This demonstrates clean architecture.";
    }
}
