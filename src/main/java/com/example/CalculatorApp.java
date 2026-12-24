package com.example;

public class CalculatorApp {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.err.println("Usage: CalculatorApp <number> <number>");
            System.exit(1);
        }

        double first = Double.parseDouble(args[0]);
        double second = Double.parseDouble(args[1]);
        System.out.println(first + second);
    }
}
