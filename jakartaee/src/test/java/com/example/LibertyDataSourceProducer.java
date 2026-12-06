package com.example;

import javax.sql.DataSource;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;
import javax.naming.InitialContext;
import javax.naming.NamingException;

/**
 * Exposes the server configured PostgreSQL {@link DataSource} as a CDI bean.
 *
 * <p>Open Liberty does not support {@link jakarta.annotation.sql.DataSourceDefinition} for an
 * application scoped data source: the annotation fails the deployment, because the container
 * resolves the JDBC driver class from the server configuration only. The data source is
 * therefore declared in the server configuration
 * ({@code src/test/arq-liberty-managed/server.xml}) and bound to {@code jdbc/MyDS}, which this
 * producer looks up.</p>
 */
@ApplicationScoped
public class LibertyDataSourceProducer {

    /** The JNDI name of the data source declared in the Open Liberty server configuration. */
    private static final String DATA_SOURCE_NAME = "jdbc/MyDS";

    @Produces
    @ApplicationScoped
    public DataSource expose() {
        try {
            return (DataSource) new InitialContext().lookup(DATA_SOURCE_NAME);
        } catch (NamingException e) {
            throw new IllegalStateException(
                    "Cannot look up the " + DATA_SOURCE_NAME + " data source", e);
        }
    }
}