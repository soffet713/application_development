package org.example.ASD_C7_M3L207_Activity.service;

import org.example.ASD_C7_M3L207_Activity.controller.CalculatorController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class CalculatorService {
    // Logger for this class
    private static final Logger logger = LoggerFactory.getLogger(CalculatorService.class);
    public double calculate(double num1, double num2, String operation) {
        // Log the received operation
        logger.info("Received request to calculate: {}", operation);
        switch (operation.toLowerCase()) {
            case "add":
                return num1 + num2;
            case "subtract":
                return num1 - num2;
            case "multiply":
                return num1 * num2;
            case "divide":
                if (num2 == 0) throw new IllegalArgumentException("Cannot divide by zero");
                return num1 / num2;
            default:
                throw new IllegalArgumentException("Invalid operation");
        }
    }
}
