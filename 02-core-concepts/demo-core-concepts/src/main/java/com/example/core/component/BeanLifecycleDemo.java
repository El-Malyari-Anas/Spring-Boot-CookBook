package com.example.core.component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class BeanLifecycleDemo {

    public BeanLifecycleDemo() {
        System.out.println(">> Lifecycle: Constructor Called");
    }

    @PostConstruct
    public void init() {
        System.out.println(">> Lifecycle: @PostConstruct (Bean is ready)");
    }

    @PreDestroy
    public void destroy() {
        System.out.println(">> Lifecycle: @PreDestroy (Bean is about to be destroyed)");
    }
}
