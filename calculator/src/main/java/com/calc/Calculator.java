package com.calc;

import java.util.HashMap;
import java.util.Map;

import com.calc.ops.*;

public class Calculator {

    private final Map<String, Operation> operations = new HashMap<>();

    public Calculator() {
        operations.put("+", new Addition());
        operations.put("-", new Subtraction());
        operations.put("*", new Multiplication());
        operations.put("/", new Division());
    }

    public double calculate(double a, String op, double b) {

        Operation operation = operations.get(op);

        if (operation == null)
            throw new IllegalArgumentException("Unknown operator.");

        return operation.calculate(a, b);
    }
}