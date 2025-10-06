package org.example.ASD_C7_M3L207_Activity.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.example.ASD_C7_M3L207_Activity.service.CalculatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/calculator")
public class CalculatorController {
    // Logger for this class
    private static final Logger logger = LoggerFactory.getLogger(CalculatorController.class);
    @Autowired
    private CalculatorService calculatorService;

    // Setter method for manual injection during testing
    public void setCalculatorService(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    @GetMapping("/calculate")
    public double calculate(
            @RequestParam double num1,
            @RequestParam double num2,
            @RequestParam String operation) {
        // Log the received operation
        logger.info("Received request to calculate: {}", operation);
        return calculatorService.calculate(num1, num2, operation);
    }
}
