package com.example;

import io.github.fludakit.fx.cdi.StageReady;
import org.jboss.weld.environment.se.Weld;
import org.jboss.weld.environment.se.WeldContainer;
import javafx.application.Application;
import javafx.stage.Stage;

/**
 * JavaFX application that boots Weld and fires the primary stage as a {@code @StageReady} event.
 *
 * <pre>{@code
 * ./mvnw -pl fx-controlfx javafx:run
 * }</pre>
 */
public class ControlFxExample extends Application {

    private Weld weld;
    private WeldContainer container;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void init() {
        weld = new Weld();
        container = weld.initialize();
    }

    @Override
    public void start(Stage stage) {
        container.getBeanManager()
                .getEvent()
                .select(Stage.class, StageReady.Literal.INSTANCE)
                .fire(stage);
    }

    @Override
    public void stop() {
        weld.shutdown();
    }
}
