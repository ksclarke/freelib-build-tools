package info.freelibrary.sample;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Verifies that JUnit 5 tests run, and with the version managed by freelib-parent, when a child project declares
 * the JUnit 5 artifacts without versions.
 */
final class JUnitBomTest {

    /**
     * Tests that the JUnit Jupiter version on the test classpath is the one freelib-parent manages.
     */
    @Test
    void testJupiterVersionMatchesParent() {
        final String expected = System.getProperty("expected.junit.version");

        assertNotNull(expected, "expected.junit.version was not passed to the test JVM");
        assertFalse(expected.startsWith("@"), "expected.junit.version was not filtered: " + expected);
        assertEquals(expected, Test.class.getPackage().getImplementationVersion());
    }

    /**
     * Tests that junit-jupiter-params resolves and parameterized tests run.
     *
     * @param aValue A test value
     */
    @ParameterizedTest
    @ValueSource(strings = { "a", "bb" })
    void testParameterized(final String aValue) {
        assertFalse(aValue.isEmpty());
    }
}
