package com.example;

import io.github.fludakit.fx.cdi.StageReady;
import net.rgielen.fxweaver.core.FxWeaver;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;

@ApplicationScoped
public class PrimaryStageInitializer {

    @Inject
    FxWeaver fxWeaver;

    public void onReady(@Observes @StageReady Stage stage) {
        stage.setTitle("FluDa FX");
        Parent root = fxWeaver.loadView(HelloController.class);
        stage.setScene(new Scene(root, 420, 240));
        stage.show();
    }
}
