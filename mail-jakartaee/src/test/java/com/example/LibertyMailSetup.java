package com.example;

import io.github.fludakit.mail.cdi.JakartaMail;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Singleton;
import jakarta.mail.Session;

import javax.naming.InitialContext;
import javax.naming.NamingException;

/**
 * Exposes the server configured mail session as a CDI bean.
 *
 * <p>Open Liberty declares the mail session in the server configuration
 * ({@code src/test/arq-liberty-managed/server.xml}) and binds it to {@code mail/mySession},
 * which this producer looks up. GlassFish and WildFly use the portable
 * {@link jakarta.mail.MailSessionDefinition} annotation of {@link MailSetup} instead.</p>
 */
@ApplicationScoped
public class LibertyMailSetup {

    /** The JNDI name of the mail session declared in the Open Liberty server configuration. */
    private static final String MAIL_SESSION_NAME = "mail/mySession";

    @Produces
    @Singleton
    @JakartaMail
    public Session expose() {
        try {
            return (Session) new InitialContext().lookup(MAIL_SESSION_NAME);
        } catch (NamingException e) {
            throw new IllegalStateException(
                    "Cannot look up the " + MAIL_SESSION_NAME + " mail session", e);
        }
    }
}