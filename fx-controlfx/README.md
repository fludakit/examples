# FX ControlFX

A small name-and-email form. FluDa FX CDI loads the FXML controller as a CDI bean. ControlFX `ValidationSupport` checks the fields after FXML injection. Save stays disabled while the form is invalid.

Validation stays in the controller. This example does not wrap ControlFX in a FluDa module, and it does not use Hibernate Validator.

## Requirements

- JDK 25. JavaFX 25 does not run on an older JDK.
- Maven 3.9+ (or the included Maven wrapper `./mvnw`)
- `fluda-fx-core` and `fluda-fx-cdi` installed in the local Maven repository, including `io.github.fludakit.fx.cdi.CdiApplication`

`CdiApplication` is on [fludakit/fx#8](https://github.com/fludakit/fx/pull/8) until that change is merged:

```bash
git clone --branch cursor/cdi-application-c418 https://github.com/fludakit/fx.git
cd fx
./mvnw clean install
```

## Run

From the examples repository root:

```bash
# tests: no window; checks CDI injection of the FXML controller
./mvnw -pl fx-controlfx test

# window
./mvnw -pl fx-controlfx javafx:run
```

The window title is **FluDa FX ControlFX**.

- An empty name shows `Name is required`.
- An empty email shows `Email is required`.
- An email that does not contain `@` and a domain shows `Email is invalid`.
- **Save** stays disabled until both fields are valid. A successful save writes a confirmation under the button.

## What to look at

- The Maven main class is `io.github.fludakit.fx.cdi.CdiApplication`. It starts JavaFX, starts the CDI SE container, fires `@StageReady`, shows the stage once a scene is set, and closes the container in `stop()`.
- Weld SE stays on the classpath, and this archive keeps `META-INF/beans.xml` so controllers and observers are discovered.
- `PrimaryStageInitializer` observes `@StageReady` and loads the view with `fxWeaver.loadView(PersonController.class)`.
- `PersonController` is `@Dependent` `@FxmlView` and injects `PersonService`.
- `initialize()` creates `ValidationSupport`, calls `registerValidator` on the name and email fields, and binds Save to `invalidProperty()`. That work waits until FXML has assigned those fields.
