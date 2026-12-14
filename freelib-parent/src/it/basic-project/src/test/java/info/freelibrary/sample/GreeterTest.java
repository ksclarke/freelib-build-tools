package info.freelibrary.sample;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Unit tests for {@link Greeter}.
 */
public final class GreeterTest {

    /**
     * Tests greeting formatting.
     */
    @Test
    public void testGreet() {
        final Greeter greeter = new Greeter("Hello");
        assertEquals("Hello, World!", greeter.greet("World"));
    }
}
