package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AppTest {

    private App app;

    @BeforeEach
    void setUp() {
        app = new App();
    }

    @Test
    void testAdd() {
        assertEquals(15, app.add(10, 5));
        assertEquals(0, app.add(-5, 5));
    }

    @Test
    void testSubtract() {
        assertEquals(5, app.subtract(10, 5));
        assertEquals(-10, app.subtract(-5, 5));
    }

    @Test
    void testMultiply() {
        assertEquals(50, app.multiply(10, 5));
        assertEquals(0, app.multiply(10, 0));
    }

    @Test
    void testDivide() {
        assertEquals(2.0, app.divide(10, 5));
    }

    @Test
    void testDivideByZeroThrowsException() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> app.divide(10, 0)
        );
        assertEquals("Cannot divide by zero", exception.getMessage());
    }
}
