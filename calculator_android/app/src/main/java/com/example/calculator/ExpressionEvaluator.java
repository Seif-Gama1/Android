package com.example.calculator;

public class ExpressionEvaluator {
    private static String expression;
    private static int pos;

    public static double evaluate(String expr) {
        expression = expr.replaceAll("\\s+", "");
        pos = 0;
        double result = parseExpression();
        if (pos != expression.length())
            throw new RuntimeException("Invalid");

        return result;
    }

    private static double parseExpression() {
        double value = parseTerm();

        while (pos < expression.length()) {
            char op = expression.charAt(pos);
            if (op == '+' || op == '-') {
                pos++;
                double next = parseTerm();
                if (op == '+')
                    value += next;
                else
                    value -= next;
            }
            else
                break;
        }
        return value;
    }

    private static double parseTerm() {
        double value = parseFactor();

        while (pos < expression.length()) {
            char op = expression.charAt(pos);
            if (op == '*' || op == '/') {
                pos++;
                double next = parseFactor();
                if (op == '*')
                    value *= next;
                else{
                    if (next == 0)
                        throw new ArithmeticException();
                    value /= next;
                }
            }
            else
                break;
        }
        return value;
    }

    private static double parseFactor() {
        if (expression.charAt(pos) == '(') {
            pos++;
            double value = parseExpression();
            if (expression.charAt(pos) != ')')
                throw new RuntimeException();

            pos++;
            return value;
        }

        int start = pos;

        while (pos < expression.length()) {
            char c = expression.charAt(pos);
            if (Character.isDigit(c) || c == '.')
                pos++;
            else
                break;
        }

        if (start == pos)
            throw new RuntimeException();

        return Double.parseDouble(expression.substring(start, pos));
    }
}