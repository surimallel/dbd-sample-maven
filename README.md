# Sample Maven Java Project

A small Java 17 console application built with Maven. It prints a greeting,
using the first command-line argument as the name (or `World` if none is given).

## Build and test

```shell
mvn test
mvn package
```

`mvn test` will report one intentional failure in
`demonstratesFailureForAnIncorrectExpectedGreeting`; its expected greeting
deliberately does not match the actual result.

## Run

After building, run the application from the project root:

```shell
java -cp target/classes com.example.App
java -cp target/classes com.example.App Maven
```
