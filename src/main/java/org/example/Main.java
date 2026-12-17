package org.example;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static String fizzBuzz(int n) {
        if (n % 5 == 0 && n % 7 == 0) {
            return "fizzbuzz";
        }
        if (n % 5 == 0) {
            return "fizz";
        }
        if (n % 7 == 0) {
            return "buzz";
        }
        return Integer.toString(n);
    }

    public static String reverse(String text) {
        StringBuilder result = new StringBuilder();
        for (int i = text.length() - 1; i >= 0; i--) {
            result.append(text.charAt(i));
        }
        return result.toString();
    }

    public static double[] roots(double a, double b, double c) {
        if (a == 0) {
            throw new IllegalArgumentException("Уравнение не квадратное");
        }
        double d = b * b - 4 * a * c;
        if (d < 0) {
            return new double[0];
        }
        if (d == 0) {
            return new double[]{-b / (2 * a)};
        }
        double sqrtD = Math.sqrt(d);
        return new double[]{(-b - sqrtD) / (2 * a), (-b + sqrtD) / (2 * a)};
    }

    public static double seriesSum() {
        double sum = 0;
        for (int n = 2; ; n++) {
            double term = 1.0 / (n * n + n - 2);
            if (term < 1e-6) {
                return sum;
            }
            sum += term;
        }
    }

    public static boolean isPalindrome(String text) {
        int left = 0;
        int right = text.length() - 1;
        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println("1. FizzBuzz");
        for (int i = 1; i <= 500; i++) {
            System.out.print(fizzBuzz(i));
            System.out.print(i % 10 == 0 ? "\n" : " ");
        }

        String text = "make install";
        System.out.println("2. " + text + " -> " + reverse(text));

        Scanner input = new Scanner(System.in);
        System.out.println("3. Введите a, b, c через пробел или нажмите Enter для 1 -3 2");
        String line = input.hasNextLine() ? input.nextLine().trim() : "";
        if (line.isEmpty()) {
            line = "1 -3 2";
        }
        String[] parts = line.replace(',', '.').split("\\s+");
        try {
            if (parts.length != 3) {
                throw new NumberFormatException();
            }
            double a = Double.parseDouble(parts[0]);
            double b = Double.parseDouble(parts[1]);
            double c = Double.parseDouble(parts[2]);
            if (!Double.isFinite(a) || !Double.isFinite(b) || !Double.isFinite(c)) {
                throw new NumberFormatException();
            }
            System.out.println("a = " + a + ", b = " + b + ", c = " + c);
            double[] x = roots(a, b, c);
            if (x.length == 0) {
                System.out.println("нет вещественных корней");
            } else if (x.length == 1) {
                System.out.println("x = " + x[0]);
            } else {
                System.out.println("x1 = " + x[0] + ", x2 = " + x[1]);
            }
        } catch (NumberFormatException e) {
            System.out.println("Нужно ввести три числа");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.printf(Locale.ROOT, "4. Сумма ряда = %.12f%n", seriesSum());

        System.out.println("5. Введите строку для проверки");
        String word = input.hasNextLine() ? input.nextLine() : "шалаш";
        System.out.println("«" + word + "» - " + (isPalindrome(word) ? "палиндром" : "не палиндром"));
    }
}
