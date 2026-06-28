package com.ap;

public class MathHelper {
    public static int multiply(int a, int b) {
        int c = 0;
        for (int i = 0; i < b; i++) {
            c += a;
        }
        return c;
    }

    public static int square(int x) {
        return x * x;
    }

    public static int max(int a, int b) {
        return a > b ? a : b;
    }
}