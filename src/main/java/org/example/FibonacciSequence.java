package org.example;

import java.math.BigInteger;
import java.util.Scanner;

public class FibonacciSequence {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите количество чисел Фибоначчи (N): ");
        int N = scanner.nextInt();

        if (N <= 0) {
            System.out.println("Введите положительное число N!");
            return;
        }

        BigInteger a = BigInteger.ONE;
        BigInteger b = BigInteger.ONE;

        System.out.println("Последовательность Фибоначчи:");

        if (N >= 1) System.out.print(a + " ");
        if (N >= 2) System.out.print(b + " ");


        for (int i = 3; i <= N; i++) {
            BigInteger next = a.add(b);
            System.out.print(next + " ");
            a = b;
            b = next;
        }

        scanner.close();
    }
}