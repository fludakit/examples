package com.example;

import net.rgielen.fxweaver.core.FxmlView;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;

@Dependent
@FxmlView
public class HelloController {

    private final GreetingService greeting;

    @FXML
    private Label message;

    @Inject
    public HelloController(GreetingService greeting) {
        this.greeting = greeting;
    }

    @FXML
    void initialize() {
        message.setText(greeting.text());
    }

    public GreetingService greeting() {
        return greeting;
    }

    public String text() {
        return greeting.text();
    }
}
