package com.example;

/**
 * Simple Calculator application for Jenkins CI/CD practice.
 */
public class App {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return (double) a / b;
    }

    public static void main(String[] args) {
        App app = new App();
        System.out.println("Jenkins Java Demo App Running!");
        System.out.println("10 + 5 = " + app.add(10, 5));
        System.out.println("10 - 5 = " + app.subtract(10, 5));
        System.out.println("10 * 5 = " + app.multiply(10, 5));
        System.out.println("10 / 5 = " + app.divide(10, 5));
    }
}
