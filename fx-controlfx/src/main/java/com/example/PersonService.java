package com.example;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PersonService {

    public String save(String name, String email) {
        return "Saved " + name.trim() + " <" + email.trim() + ">";
    }
}
