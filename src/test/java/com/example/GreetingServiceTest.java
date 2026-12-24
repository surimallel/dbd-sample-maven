package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GreetingServiceTest {
    @Test
    void greetsTheProvidedName() {
        assertEquals("Hello, Maven!", new GreetingService().greet("Maven"));
    }

    @Test
    void demonstratesFailureForAnIncorrectExpectedGreeting() {
        assertEquals("Hello, Java!", new GreetingService().greet("Maven"));
    }
}
