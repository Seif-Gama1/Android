package com.calc;

import java.util.Scanner;
// import com.calc.ops.*;

public class Main {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        Scanner sc = new Scanner(System.in);

        String choice;
        do {
            System.out.print("Enter calculation \"a op b\": ");

            double a = sc.nextDouble();
            String op = sc.next();
            double b = sc.nextDouble();

            System.out.println("Result = " + calc.calculate(a, op, b));

            System.out.print("Continue? (y/n): ");
            choice = sc.next();
        } while (choice.equals("y"));

        sc.close();
    }
}