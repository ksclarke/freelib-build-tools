package info.freelibrary.sample;

/**
 * Class with an intentional Checkstyle violation (parameter name does not start with 'a').
 */
public final class BadStyle {

    /**
     * Returns the supplied name.
     *
     * @param name A parameter name that violates Checkstyle's ParameterName rule
     * @return The supplied name
     */
    public String greet(final String name) {
        return name;
    }
}
