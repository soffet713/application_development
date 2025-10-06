package com.example.slf4j.test;

import com.example.slf4j.service.GreetingService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Write tests to validate the GreetingService functionality.
 */
public class GreetingServiceTest {

    // Instance of GreetingService for testing
    private final GreetingService greetingService = new GreetingService();

    //TODO 6a: Test getGreeting with a valid name input.
    @Test
    public void testGetGreeting_withName() {
        String result = greetingService.getGreeting("John");
        assertEquals("Hello, John!", result,
                "Greeting should include the provided name");
    }

    //TODO 6b: Test getGreeting with an empty name input.
    @Test
    public void testGetGreeting_withEmptyName() {
        String result = greetingService.getGreeting("");
        assertEquals("Hello, Guest!", result,
                "Greeting should default to 'Guest' for empty input");
    }

    //TODO 6c: Test getGreeting with a null name input.
    @Test
    public void testGetGreeting_withNullName() {
        String result = greetingService.getGreeting(null);
        assertEquals("Hello, Guest!", result,
                "Greeting should default to 'Guest' for null input");
    }

    //TODO 6d: Test getGreeting with a long name input.
    @Test
    public void testGetGreeting_withLongName() {
        String result = greetingService.getGreeting("Alexander Morris");
        assertEquals("Hello, Alexander Morris! You have got a long name.",
                result, "Greeting should indicate a long name for inputs longer than the threshold");
    }
}
