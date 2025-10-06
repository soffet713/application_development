package com.example.slf4j.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Service class to generate greeting messages.
 */
public class GreetingService {
    private static final Logger logger = LoggerFactory.getLogger(GreetingService.class);
    // Replace magic number with a constant variable for readability
    private static final int NAME_LENGTH_THRESHOLD = 11;

    // Review SLF4J Logging to GreetingService
    /**
     * Rename 'function1' to 'getGreeting' for better readability.
     * Generates a greeting message based on the provided name.
     *
     * @param name the name of the person
     * @return the generated greeting message
     */
    public String getGreeting(String name) {
        if (name == null || name.isEmpty()) {
            logger.warn("Name parameter is empty or null, defaulting to 'Guest'");
            return "Hello, Guest!";
        }

        // Use the constant instead of a hardcoded threshold
        if (name.length() > NAME_LENGTH_THRESHOLD) {
            logger.info("You have got a long name: {}", name);
            return "Hello, " + name + "! You have got a long name.";
        } else {
            logger.info("Generating greeting for: {}", name);
        }

        return "Hello, " + name + "!";
    }
}
