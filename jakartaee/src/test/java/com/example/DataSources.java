package com.example;

/**
 * Picks the data source producer that matches the container the tests run against.
 *
 * <p>GlassFish and WildFly create the data source from the portable
 * {@link jakarta.annotation.sql.DataSourceDefinition} annotation on
 * {@link DataSourceProducer}. Open Liberty does not support the annotation for an application
 * scoped data source and configures the data source in the server instead, see
 * {@link LibertyDataSourceProducer}.</p>
 */
final class DataSources {

    /** The Arquillian qualifier of the Open Liberty managed container. */
    private static final String LIBERTY = "liberty-managed";

    private DataSources() {
    }

    /**
     * The data source producer class to add to the deployment.
     *
     * @return the producer matching the container under test
     */
    static Class<?> producer() {
        return LIBERTY.equals(System.getProperty("arquillian.launch"))
                ? LibertyDataSourceProducer.class
                : DataSourceProducer.class;
    }
}