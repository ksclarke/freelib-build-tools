package info.freelibrary.sample;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Integration tests for {@link Greeter}.
 */
public final class GreeterIT {

    /**
     * Tests greeting formatting in an integration test executed by Failsafe.
     */
    @Test
    public void testGreetIntegration() {
        final Greeter greeter = new Greeter("Welcome");
        assertEquals("Welcome, FreeLibrary!", greeter.greet("FreeLibrary"));
    }
}
