package com.example;

/**
 * Picks the mail session setup that matches the container the tests run against.
 *
 * <p>GlassFish and WildFly create the mail session from the portable
 * {@link jakarta.mail.MailSessionDefinition} annotation on {@link MailSetup}. Open Liberty
 * declares the mail session in the server instead, see {@link LibertyMailSetup}.</p>
 */
final class MailSetups {

    /** The Arquillian qualifier of the Open Liberty managed container. */
    private static final String LIBERTY = "liberty-managed";

    private MailSetups() {
    }

    /**
     * The mail session setup class to add to the deployment.
     *
     * @return the setup matching the container under test
     */
    static Class<?> setup() {
        return LIBERTY.equals(System.getProperty("arquillian.launch"))
                ? LibertyMailSetup.class
                : MailSetup.class;
    }
}