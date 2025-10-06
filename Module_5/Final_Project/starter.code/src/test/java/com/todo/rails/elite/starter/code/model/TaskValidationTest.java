package com.todo.rails.elite.starter.code.model;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

// Test Validation Logic. Write tests to verify that invalid inputs (e.g., empty title) are rejected.

public class TaskValidationTest {
    private Validator validator;

    @BeforeEach
    void setUp() {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            validator = factory.getValidator();
        } catch (Exception exception) {
            System.err.println("Error setting up validator: " + exception.getMessage());
        }
    }

    @Test
    void validateTask_Failure_EmptyTitle() {
        // Create a Task object with an empty title (violates @NotBlank)
        Task task = new Task("", "Some description.", false, LocalDate.now());

        Set<ConstraintViolation<Task>> violations = validator.validate(task);

        // 1. Assert that violations exist
        assertFalse(violations.isEmpty(), "Task with empty title must have violations.");

        // 2. Assert the specific field that failed
        ConstraintViolation<Task> violation = violations.iterator().next();
        assertEquals("title", violation.getPropertyPath().toString(), "The violation should be on the 'title' field.");
    }

    @Test
    void validateTask_Failure_NullDescription() {
        // Create a Task object with a null description (violates @NotBlank/implies @NotNull)
        Task task = new Task("Valid Title", null, false, LocalDate.now());

        Set<ConstraintViolation<Task>> violations = validator.validate(task);

        // 1. Assert that violations exist
        assertFalse(violations.isEmpty(), "Task with null description must have violations.");

        // 2. Assert the specific field that failed
        ConstraintViolation<Task> violation = violations.iterator().next();
        assertEquals("description", violation.getPropertyPath().toString(), "The violation should be on the 'description' field.");
    }

    @Test
    void validateTask_Failure_PastDueDate() {
        // Create a Task object with a due date in the past (violates @FutureOrPresent)
        Task task = new Task("Valid Title", "Valid Description", false, LocalDate.now().minusDays(1));

        Set<ConstraintViolation<Task>> violations = validator.validate(task);

        // 1. Assert that violations exist
        assertFalse(violations.isEmpty(), "Task with a past due date must have violations.");

        // 2. Assert the specific field that failed and the expected message keyword
        ConstraintViolation<Task> violation = violations.iterator().next();
        assertEquals("dueDate", violation.getPropertyPath().toString(), "The violation should be on the 'dueDate' field.");
        assertTrue(violation.getMessage().contains("future"), "Violation message should indicate date must be in future/present.");
    }
}