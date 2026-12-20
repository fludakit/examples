# FX

A JavaFX window whose FXML controller is a CDI bean. FluDa FX CDI creates the controller through FxWeaver. The application boots Weld SE, fires the primary stage as a `@StageReady` event, and injects `FxWeaver`.

This example matches [fludakit/fx](https://github.com/fludakit/fx) on `main`: JDK 25, JavaFX 25, `fluda-fx-cdi`, `CdiFxWeaver`, `CdiControllerFactory`, and `@StageReady`.

## Requirements

- JDK 25. JavaFX 25 does not run on an older JDK.
- Maven 3.9+ (or the included Maven wrapper `./mvnw`)
- `fluda-fx-core` and `fluda-fx-cdi` installed in the local Maven repository

```bash
git clone https://github.com/fludakit/fx.git
cd fx
./mvnw install -DskipTests
```

## Run

From the examples repository root:

```bash
# tests: no window; checks CDI injection of the FXML controller
./mvnw -pl fx test

# window
./mvnw -pl fx javafx:run
```

The window title is **FluDa FX**. The label reads `Hello from FluDa FX`.

## What to look at

- `FxExample` starts Weld in `init()`, fires the `Stage` with `@StageReady` in `start()`, and shuts Weld down in `stop()`.
- `PrimaryStageInitializer` observes `@StageReady` and calls `fxWeaver.loadView(HelloController.class)`.
- `HelloController` is `@Dependent` `@FxmlView` and receives `GreetingService` by constructor injection.
