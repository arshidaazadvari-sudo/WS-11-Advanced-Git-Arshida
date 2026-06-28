package com.ap;

public class BasicCalculator implements Calculator {
    @Override
    public int add(int a, int b) {
        return a + b;
    }

    @Override
    public int subtract(int a, int b) {
        return a - b;
    }

    @Override
    public int product(int a, int b) {
        return a * b;
    }

    @Override
    public double calculateArea(double a, double b) { return 2*(a+b); }
}