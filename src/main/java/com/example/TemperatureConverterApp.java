package com.example;

public class TemperatureConverterApp {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Usage: TemperatureConverterApp <celsius>");
            System.exit(1);
        }

        double celsius = Double.parseDouble(args[0]);
        double fahrenheit = celsius * 9 / 5 + 32;
        System.out.println(fahrenheit);
    }
}
