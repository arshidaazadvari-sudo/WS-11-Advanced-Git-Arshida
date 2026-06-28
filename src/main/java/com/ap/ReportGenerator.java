package com.ap;

public class ReportGenerator {
    public void generate(int x, int y) {
        Calculator calc = new BasicCalculator();
        int sum = calc.add(x, y);
        int diff = calc.subtract(x, y);
        int product = calc.product(x, y);
        int max = MathHelper.max(x, y);
        System.out.println("Sum: " + sum + ", Diff: " + diff +
                ", Product: " + product + ", Max: " + max);
    }
}