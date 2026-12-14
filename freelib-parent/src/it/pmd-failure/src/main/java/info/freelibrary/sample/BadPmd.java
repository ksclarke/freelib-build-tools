package info.freelibrary.sample;

/**
 * Class with an intentional PMD violation (unused private field).
 */
public final class BadPmd {

    /** Unused field to trigger PMD. */
    private final String myUnused = "unused";

    /**
     * Returns a constant string.
     *
     * @return A constant string
     */
    public String value() {
        return "ok";
    }
}
