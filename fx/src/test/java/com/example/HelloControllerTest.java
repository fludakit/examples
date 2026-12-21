package com.example;

import io.github.fludakit.fx.cdi.CdiApplication;
import io.github.fludakit.fx.cdi.CdiControllerFactory;
import io.github.fludakit.fx.cdi.CdiFxWeaver;
import io.github.fludakit.fx.cdi.FxWeaverProducer;
import net.rgielen.fxweaver.core.FxWeaver;
import org.jboss.weld.junit5.WeldInitiator;
import org.jboss.weld.junit5.WeldJunit5Extension;
import org.jboss.weld.junit5.WeldSetup;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import jakarta.inject.Inject;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests the FX example with Weld and the CDI FxWeaver.
 * Uses {@link WeldInitiator} to explicitly declare all beans.
 * Does not open a window: {@code getBean} checks injection without loading FXML.
 */
@ExtendWith(WeldJunit5Extension.class)
class HelloControllerTest {

    @WeldSetup
    WeldInitiator setup = WeldInitiator
            .from(FxWeaverProducer.class, CdiControllerFactory.class, GreetingService.class,
                    HelloController.class, PrimaryStageInitializer.class)
            .build();

    @Inject
    FxWeaver fxWeaver;

    @Inject
    CdiFxWeaver cdiFxWeaver;

    @Test
    void controllerIsACdiBean() {
        assertNotNull(fxWeaver);
        HelloController first = fxWeaver.getBean(HelloController.class);
        HelloController second = cdiFxWeaver.getBean(HelloController.class);

        assertEquals("Hello from FluDa FX", first.text());
        assertNotSame(first, second);
        assertSame(first.greeting(), second.greeting());
    }

    @Test
    void mainClassIsCdiApplication() throws Exception {
        assertTrue(javafx.application.Application.class.isAssignableFrom(CdiApplication.class));
        assertNotNull(CdiApplication.class.getMethod("main", String[].class));
    }
}
