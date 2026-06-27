package com.calc.ops;

public class Addition implements Operation {

    @Override
    public double calculate(double a, double b) {
        return a + b;
    }
}