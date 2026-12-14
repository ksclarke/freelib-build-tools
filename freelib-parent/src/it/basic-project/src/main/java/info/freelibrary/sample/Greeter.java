package info.freelibrary.sample;

/**
 * A simple greeter used to verify compilation, tests, Checkstyle, PMD, JaCoCo, and Javadocs.
 */
public final class Greeter {

    /** The greeting prefix. */
    private final String myPrefix;

    /**
     * Creates a new greeter with the given prefix.
     *
     * @param aPrefix A greeting prefix
     */
    public Greeter(final String aPrefix) {
        myPrefix = aPrefix;
    }

    /**
     * Builds a greeting for the supplied name.
     *
     * @param aName A name to greet
     * @return The formatted greeting
     */
    public String greet(final String aName) {
        return myPrefix + ", " + aName + "!";
    }
}
