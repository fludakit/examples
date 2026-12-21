# FX

A JavaFX window whose FXML controller is a CDI bean. FluDa FX CDI creates the controller through FxWeaver. The Maven main class is `io.github.fludakit.fx.cdi.CdiApplication`. That class starts JavaFX, starts the CDI SE container, fires the primary stage with `@StageReady`, shows the stage once a scene is set, and closes the container in `stop`.

This example keeps Weld SE and the application's `META-INF/beans.xml`. The view is named in the `@StageReady` observer with `fxWeaver.loadView(HelloController.class)`. Controllers stay `@Dependent` `@FxmlView`, and the weaver stays `CdiFxWeaver`.

`CdiApplication` is on [fludakit/fx pull request 8](https://github.com/fludakit/fx/pull/8) (branch `cursor/cdi-application-c418`) until that change is merged or published. A published `1.0.0-SNAPSHOT` of `fluda-fx-cdi` does not provide this class until then.

## Requirements

- JDK 25. JavaFX 25 does not run on an older JDK.
- Maven 3.9+ (or the included Maven wrapper `./mvnw`)
- `fluda-fx-core` and `fluda-fx-cdi` installed in the local Maven repository

Until `CdiApplication` is on `main` or published, install from the pull request branch:

```bash
git clone https://github.com/fludakit/fx.git
cd fx
git fetch origin cursor/cdi-application-c418
git checkout cursor/cdi-application-c418
./mvnw clean install
```

## Run

From the examples repository root:

```bash
# tests: no window; checks CDI injection of the FXML controller
./mvnw -pl fx test

# window. Use the JavaFX Maven plugin. A plain classpath `java` launch fails because JavaFX is missing.
./mvnw -pl fx javafx:run
```

The window title is **FluDa FX**. The label reads `Hello from FluDa FX`.

## What to look at

- `fx/pom.xml` declares `io.github.fludakit.fx.cdi.CdiApplication` as the JavaFX Maven plugin main class.
- `weld-se-core` is a runtime dependency, and `META-INF/beans.xml` is on the application archive.
- `PrimaryStageInitializer` observes `@StageReady` and calls `fxWeaver.loadView(HelloController.class)`.
- `HelloController` is `@Dependent` `@FxmlView` and receives `GreetingService` by constructor injection.
