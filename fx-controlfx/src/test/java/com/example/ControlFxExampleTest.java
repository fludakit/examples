package com.example;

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

/**
 * Tests the ControlFX example with Weld and the CDI FxWeaver.
 * Uses {@link WeldInitiator} to explicitly declare all beans.
 * Does not open a window: {@code getBean} checks injection without loading FXML.
 */
@ExtendWith(WeldJunit5Extension.class)
class ControlFxExampleTest {

    @WeldSetup
    WeldInitiator setup = WeldInitiator
            .from(FxWeaverProducer.class, CdiControllerFactory.class, PersonService.class,
                    PersonController.class, PrimaryStageInitializer.class)
            .build();

    @Inject
    FxWeaver fxWeaver;

    @Inject
    CdiFxWeaver cdiFxWeaver;

    @Test
    void controllerIsACdiBean() {
        assertNotNull(fxWeaver);
        PersonController first = fxWeaver.getBean(PersonController.class);
        PersonController second = cdiFxWeaver.getBean(PersonController.class);

        assertEquals("Saved Ada <ada@example.com>", first.people().save("Ada", "ada@example.com"));
        assertNotSame(first, second);
        assertSame(first.people(), second.people());
    }
}
