package com.example;

import net.rgielen.fxweaver.core.FxmlView;
import org.controlsfx.validation.Severity;
import org.controlsfx.validation.ValidationResult;
import org.controlsfx.validation.ValidationSupport;
import org.controlsfx.validation.Validator;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;

import java.util.regex.Pattern;

@Dependent
@FxmlView
public class PersonController {

    private static final Pattern EMAIL = Pattern.compile("\\S+@\\S+\\.\\S+");

    private final PersonService people;
    private ValidationSupport validation;

    @FXML
    private TextField name;

    @FXML
    private TextField email;

    @FXML
    private Button save;

    @FXML
    private Label nameError;

    @FXML
    private Label emailError;

    @FXML
    private Label status;

    @Inject
    public PersonController(PersonService people) {
        this.people = people;
    }

    @FXML
    void initialize() {
        validation = new ValidationSupport();
        validation.registerValidator(name, Validator.createEmptyValidator("Name is required"));
        validation.registerValidator(email, Validator.combine(
                Validator.createEmptyValidator("Email is required"),
                this::emailFormat));
        validation.initInitialDecoration();
        save.setDisable(true);
        validation.validationResultProperty().addListener((obs, oldResult, result) -> showErrors());
        // registerValidator checks the current value on the next JavaFX pulse.
        Platform.runLater(() -> {
            showErrors();
            save.disableProperty().bind(validation.invalidProperty());
        });
    }

    @FXML
    void onSave() {
        status.setText(people.save(name.getText(), email.getText()));
    }

    public PersonService people() {
        return people;
    }

    private ValidationResult emailFormat(Control control, String value) {
        String text = value == null ? "" : value.trim();
        boolean invalid = !text.isEmpty() && !EMAIL.matcher(text).matches();
        return ValidationResult.fromErrorIf(control, "Email is invalid", invalid);
    }

    private void showErrors() {
        nameError.setText(errorText(name));
        emailError.setText(errorText(email));
    }

    private String errorText(Control control) {
        return validation.getHighestMessage(control)
                .filter(message -> message.getSeverity() == Severity.ERROR)
                .map(message -> message.getText())
                .orElse("");
    }
}
