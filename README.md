# FluDa Examples

Runnable examples for the FluDa clients.

## Build status

- `vanilla`: [![Vanilla](https://github.com/fludakit/examples/actions/workflows/vanilla.yml/badge.svg)](https://github.com/fludakit/examples/actions/workflows/vanilla.yml)
- `javase`: [![Java SE](https://github.com/fludakit/examples/actions/workflows/javase.yml/badge.svg)](https://github.com/fludakit/examples/actions/workflows/javase.yml)
- `fx`: [![FX](https://github.com/fludakit/examples/actions/workflows/fx.yml/badge.svg)](https://github.com/fludakit/examples/actions/workflows/fx.yml)
- `fx-controlfx`: [![FX ControlFX](https://github.com/fludakit/examples/actions/workflows/fx-controlfx.yml/badge.svg)](https://github.com/fludakit/examples/actions/workflows/fx-controlfx.yml)
- `servlet`: [![Servlet](https://github.com/fludakit/examples/actions/workflows/servlet.yml/badge.svg)](https://github.com/fludakit/examples/actions/workflows/servlet.yml)
- `jakartaee`: [![GlassFish](https://github.com/fludakit/examples/actions/workflows/jakartaee-glassfish.yml/badge.svg)](https://github.com/fludakit/examples/actions/workflows/jakartaee-glassfish.yml) [![WildFly](https://github.com/fludakit/examples/actions/workflows/jakartaee-wildfly.yml/badge.svg)](https://github.com/fludakit/examples/actions/workflows/jakartaee-wildfly.yml) [![Open Liberty](https://github.com/fludakit/examples/actions/workflows/jakartaee-liberty.yml/badge.svg)](https://github.com/fludakit/examples/actions/workflows/jakartaee-liberty.yml)
- `sql-init`: [![SQL Init](https://github.com/fludakit/examples/actions/workflows/sql-init.yml/badge.svg)](https://github.com/fludakit/examples/actions/workflows/sql-init.yml)
- `data`: [![Data](https://github.com/fludakit/examples/actions/workflows/data.yml/badge.svg)](https://github.com/fludakit/examples/actions/workflows/data.yml)
- `data-qbn`: [![Data QBN](https://github.com/fludakit/examples/actions/workflows/data-qbn.yml/badge.svg)](https://github.com/fludakit/examples/actions/workflows/data-qbn.yml)
- `data-aggregate`: [![Data Aggregate](https://github.com/fludakit/examples/actions/workflows/data-aggregate.yml/badge.svg)](https://github.com/fludakit/examples/actions/workflows/data-aggregate.yml)
- `jms-client-vanilla`: [![JMS Client Vanilla](https://github.com/fludakit/examples/actions/workflows/jms-client-vanilla.yml/badge.svg)](https://github.com/fludakit/examples/actions/workflows/jms-client-vanilla.yml)
- `jms-client-artemis`: [![JMS Client Artemis](https://github.com/fludakit/examples/actions/workflows/jms-client-artemis.yml/badge.svg)](https://github.com/fludakit/examples/actions/workflows/jms-client-artemis.yml)
- `jms-client-qpid`: [![JMS Client Qpid](https://github.com/fludakit/examples/actions/workflows/jms-client-qpid.yml/badge.svg)](https://github.com/fludakit/examples/actions/workflows/jms-client-qpid.yml)
- `jms-client-jakartaee`: [![GlassFish](https://github.com/fludakit/examples/actions/workflows/jms-client-jakartaee-glassfish.yml/badge.svg)](https://github.com/fludakit/examples/actions/workflows/jms-client-jakartaee-glassfish.yml) [![WildFly](https://github.com/fludakit/examples/actions/workflows/jms-client-jakartaee-wildfly.yml/badge.svg)](https://github.com/fludakit/examples/actions/workflows/jms-client-jakartaee-wildfly.yml) [![Open Liberty](https://github.com/fludakit/examples/actions/workflows/jms-client-jakartaee-liberty.yml/badge.svg)](https://github.com/fludakit/examples/actions/workflows/jms-client-jakartaee-liberty.yml)
- `mail-jakartaee`: [![GlassFish](https://github.com/fludakit/examples/actions/workflows/mail-jakartaee-glassfish.yml/badge.svg)](https://github.com/fludakit/examples/actions/workflows/mail-jakartaee-glassfish.yml) [![WildFly](https://github.com/fludakit/examples/actions/workflows/mail-jakartaee-wildfly.yml/badge.svg)](https://github.com/fludakit/examples/actions/workflows/mail-jakartaee-wildfly.yml) [![Open Liberty](https://github.com/fludakit/examples/actions/workflows/mail-jakartaee-liberty.yml/badge.svg)](https://github.com/fludakit/examples/actions/workflows/mail-jakartaee-liberty.yml)

## Examples

| Name | Package | Modules + runtime | Description |
|------|---------|-------------------|-------------|
| [`vanilla`](vanilla) | jar | core, H2 | The core `JdbcClient` with no CDI, backed by an in-memory H2 `DataSource`. |
| [`javase`](javase) | jar | core/cdi, H2 | Bootstrapped with Weld SE from a `main()` method. |
| [`fx`](fx) | jar | fx cdi, Weld SE, JavaFX 25 | A JavaFX window whose FXML controller is a CDI bean created by FxWeaver. The Maven main class is `CdiApplication`. Requires JDK 25. See [`fx/README.md`](fx/README.md). |
| [`fx-controlfx`](fx-controlfx) | jar | fx cdi, Weld SE, JavaFX 25, ControlFX | A name-and-email form. The FXML controller is a CDI bean. The Maven main class is `CdiApplication`. ControlFX `ValidationSupport` shows field errors and disables Save while the form is invalid. Requires JDK 25. See [`fx-controlfx/README.md`](fx-controlfx/README.md). |
| [`servlet`](servlet) | war | core/cdi, MariaDB, Tomcat 11 | Runs in a Servlet container, with the `DataSource` provided via JNDI from `META-INF/context.xml`. |
| [`jakartaee`](jakartaee) | war | core/cdi/config, PostgreSQL, GlassFish / WildFly / Open Liberty | The core and CDI modules behind a JAX-RS resource. |
| [`sql-init`](sql-init) | jar | sql-init, H2, S3 | SQL migration initialization with a custom version strategy and an S3 resource resolver. |
| [`data`](data) | jar | data, H2 | Annotation-driven repositories: CRUD, `@Find`/`@By`, cursored paging, and the `JdbcClient` escape hatch. No query-by-method-name. |
| [`data-qbn`](data-qbn) | jar | data + qbn, H2 | Finders derived from the method name (`Contains`, `Like`, offset paging) beside a hand-written `JdbcClient` query. |
| [`data-aggregate`](data-aggregate) | jar | data, H2 | A CV aggregate: embedded address, cascaded entity collections, an element collection, and a company association. |
| [`jms-client-vanilla`](jms-client-vanilla) | jar | jms core, Artemis | The core `JmsClient` with no CDI, sending and receiving a serializable payload on ActiveMQ Artemis. |
| [`jms-client-artemis`](jms-client-artemis) | jar | jms core/cdi/config, Artemis | CDI and MicroProfile Config in Java SE: the `fluda.jms.artemis.*` section builds the factory, and the client is injected. |
| [`jms-client-qpid`](jms-client-qpid) | jar | jms core/cdi/config, Qpid (AMQP 1.0) | The same application code over AMQP 1.0, configured with `fluda.jms.qpid.*`. |
| [`jms-client-jakartaee`](jms-client-jakartaee) | war | jms core/cdi, GlassFish 8 / WildFly 42 / Open Liberty | The CDI-injected `JmsClient` on a Jakarta EE server: a container-managed `JMSContext` and a `@JMSDestinationDefinition` queue. |
| [`mail-jakartaee`](mail-jakartaee) | war | mail core/cdi, GlassFish / WildFly / Open Liberty | `MailBuilder` with a `@MailSessionDefinition` session. |

The three `jms-client-*` examples need a running broker: the tests start one with Testcontainers
(Docker required), and the `main()` classes default to `tcp://localhost:61616` (Artemis) or
`amqp://localhost:5672` (Qpid). See [Run](#run) for the matching Docker Compose service, and for
running them from an IDE. The
`jms-client-jakartaee` example does not: the application server runs its own JMS provider.

## Prerequisites

- JDK 21+ (the `fx` and `fx-controlfx` examples require JDK 25)
- Maven 3.9+ (or the included Maven wrapper `./mvnw`)
- The `fluda-jdbc` library installed in your local Maven repository (JDBC examples)
- The `fluda-jms-client` library installed in your local Maven repository (JMS examples)
- The `fluda-fx` library installed in your local Maven repository (FX examples)

Install the libraries first:

```bash
git clone https://github.com/fludakit/jdbc-client.git
cd jdbc-client
./mvnw install -DskipTests

git clone https://github.com/fludakit/jms-client.git
cd jms-client
./mvnw install -DskipTests

git clone https://github.com/fludakit/fx.git
cd fx
./mvnw install -DskipTests
```

The `fx` and `fx-controlfx` examples launch `io.github.fludakit.fx.cdi.CdiApplication` from the published `fluda-fx-cdi` 1.0.0-SNAPSHOT. Tests do not import that class. See [`fx/README.md`](fx/README.md) and [`fx-controlfx/README.md`](fx-controlfx/README.md).

## Build and test

```bash
# vanilla
./mvnw -pl vanilla verify

# javase
./mvnw -pl javase verify

# fx (JDK 25; no window; checks CDI injection of the FXML controller)
./mvnw -pl fx test

# fx window (JavaFX Maven plugin; a plain classpath `java` launch fails because JavaFX is missing)
./mvnw -pl fx javafx:run

# fx-controlfx (JDK 25; no window; checks CDI injection of the FXML controller)
./mvnw -pl fx-controlfx test

# fx-controlfx window
./mvnw -pl fx-controlfx javafx:run

# servlet (requires MariaDB)
./mvnw -pl servlet -Parq-tomcat-embedded verify

# jakartaee (requires PostgreSQL)
./mvnw -pl jakartaee -Parq-glassfish-managed verify

# sql-init (requires Docker for LocalStack tests)
./mvnw -pl sql-init verify

# data repositories (requires fluda-data installed locally)
./mvnw -pl data,data-qbn,data-aggregate test

# JMS examples (require Docker for the Artemis broker container)
./mvnw -pl jms-client-vanilla,jms-client-artemis,jms-client-qpid verify

# JMS on Jakarta EE (unpacks and starts GlassFish 8 / WildFly 42)
./mvnw -pl jms-client-jakartaee -Parq-glassfish-managed verify
./mvnw -pl jms-client-jakartaee -Parq-wildfly-managed verify
```

## Run

```bash
# servlet on embedded Tomcat 11
./mvnw -pl servlet -Ptomcat-embedded clean package cargo:run

# jakartaee on GlassFish 8
./mvnw -pl jakartaee -Pglassfish clean package cargo:run

# jakartaee on WildFly 41
./mvnw -pl jakartaee -Pwildfly clean package wildfly:run
```

The JMS examples run against a local broker - an Artemis container serves all three (61616 for the
core protocol, 5672 for AMQP 1.0). It is part of `docker-compose.yml`, so:

```bash
# start just the broker (add -d --wait to block until both ports are listening)
docker compose up -d artemis

# plain JmsClient
./mvnw -pl jms-client-vanilla exec:java -Dexec.mainClass=com.example.VanillaExample

# CDI + config, Artemis native client
./mvnw -pl jms-client-artemis exec:java -Dexec.mainClass=com.example.ArtemisExample

# CDI + config, Qpid JMS over AMQP 1.0
./mvnw -pl jms-client-qpid exec:java -Dexec.mainClass=com.example.QpidExample
```

The same broker works when the examples are launched from an IDE: run `VanillaExample`,
`ArtemisExample` or `QpidExample` directly - the defaults in the sources and in
`microprofile-config.properties` already point at `localhost:61616` / `localhost:5672` with
`artemis`/`artemis`.

Point them at another broker with `JMS_BROKER_URL`, `JMS_USERNAME` and `JMS_PASSWORD`.

Start every service (databases and broker) with Docker Compose:

```bash
docker compose up -d
```
