package com.example;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class GreetingService {

    public String text() {
        return "Hello from FluDa FX";
    }
}
