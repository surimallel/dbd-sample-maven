# Sample Maven Java Project

A small Java 17 console application built with Maven. It prints a greeting,
using the first command-line argument as the name (or `World` if none is given).

## Build and test

```shell
mvn test
mvn package
```

## Run

After building, run the application from the project root:

```shell
java -cp target/classes com.example.App
java -cp target/classes com.example.App Maven
java -cp target/classes com.example.CalculatorApp 12 8
java -cp target/classes com.example.TemperatureConverterApp 25
```

`CalculatorApp` adds two numbers, and `TemperatureConverterApp` converts a
Celsius value to Fahrenheit.
