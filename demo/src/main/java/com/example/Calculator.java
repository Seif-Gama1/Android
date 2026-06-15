package com.example;

/**
 * Hello world!
 *
 */
public class Calculator {

    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if (b == 0.0) {
            System.err.println("Error: Division by zero");
            return Double.NaN; 
        }
        return a / b;
    }

    public double safeDivide(double a, double b) {
        try {
            if (b == 0.0) {
                throw new ArithmeticException("Division by zero is not allowed");
            }
            return a / b;
        } catch (ArithmeticException ex) {
            System.err.println(ex.getMessage());
            return Double.NaN;
        }
    }

    public boolean isValidResult(double result) {
        return !Double.isNaN(result) && !Double.isInfinite(result);
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();

        System.out.println("Add: " + calc.add(5, 3));
        System.out.println("Subtract: " + calc.subtract(5, 3));
        System.out.println("Multiply: " + calc.multiply(5, 3));
        System.out.println("Divide: " + calc.divide(5, 0)); // corner case

        double result = calc.divide(10, 2.5);
        System.out.println("Safe result valid? " + calc.isValidResult(result));
        System.out.println("Divide 10 / 2.5 = " + result);
    }
}