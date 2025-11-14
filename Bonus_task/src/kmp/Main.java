package kmp;

import kmp.KMP;

public class Main {
    public static void main(String[] args) {

        // ===== Короткий тест =====
        String text1 = "hello";
        String pattern1 = "ll";
        System.out.println("Short test: " + KMP.search(text1, pattern1)); // expected: 2

        // ===== Средний тест =====
        String text2 = "ababcababcababd";
        String pattern2 = "ababc";
        System.out.println("Medium test: " + KMP.search(text2, pattern2)); // expected: 0

        // ===== Длинный тест =====
        String text3 = "a".repeat(10000) + "b";
        String pattern3 = "a".repeat(5000) + "b";
        System.out.println("Long test: " + KMP.search(text3, pattern3)); // expected: 5000
    }
}
