package com.calc.ops;

public class Division implements Operation {

    @Override
    public double calculate(double a, double b) {
        if (b == 0)
            throw new IllegalArgumentException("Division by zero.");

        return a / b;
    }
}