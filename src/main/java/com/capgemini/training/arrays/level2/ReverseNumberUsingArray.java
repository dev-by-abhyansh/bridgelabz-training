package com.capgemini.training.arrays.level2;

import java.util.Scanner;

public class ReverseNumberUsingArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative number: ");
        long number = input.nextLong();
        if (number < 0) {
            System.err.println("Invalid number.");
            input.close();
            return;
        }

        long temp = number;
        int count = 1;
        while (temp >= 10) {
            count++;
            temp /= 10;
        }
        int[] digits = new int[count];
        for (int i = 0; i < digits.length; i++) {
            digits[i] = (int) (number % 10);
            number /= 10;
        }

        int[] reversed = new int[digits.length];
        for (int i = 0; i < digits.length; i++) {
            reversed[i] = digits[digits.length - 1 - i];
        }

        System.out.print("Digits in reverse order: ");
        for (int i = 0; i < reversed.length; i++) System.out.print(reversed[i]);
        System.out.println();
        input.close();
    }
}
