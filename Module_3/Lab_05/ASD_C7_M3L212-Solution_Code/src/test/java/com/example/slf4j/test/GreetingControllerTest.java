package com.example.slf4j.test;

import com.example.slf4j.controller.GreetingController;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Write tests to validate the GreetingController functionality.
 */
public class GreetingControllerTest {

    // Instance of GreetingController for testing
    private final GreetingController controller = new GreetingController();

    //TODO 7a: Test sayHello with a valid name input.
    @Test
    public void testSayHello_withName() {
        String result = controller.sayHello("John");
        assertEquals("Hello, John!", result,
                "Controller should return the correct greeting for a valid name");
    }

    //TODO 7b: Test sayHello with an empty name input.
    @Test
    public void testSayHello_withEmptyName() {
        String result = controller.sayHello("");
        assertEquals("Hello, Guest!", result,
                "Controller should handle empty names by defaulting to 'Guest'");
    }

    //TODO 7c: Test sayHello with a null name input.
    @Test
    public void testSayHello_withNullName() {
        String result = controller.sayHello(null);
        assertEquals("Hello, Guest!", result,
                "Controller should handle null names by defaulting to 'Guest'");
    }

    //TODO 7d: Test sayHello with a long name input.
    @Test
    public void testSayHello_withLongName() {
        String result = controller.sayHello("Alexander Morris");
        assertEquals("Hello, Alexander Morris! You have got a long name.",
                result, "Controller should identify names longer than the threshold");
    }
}
