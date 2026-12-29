package com.capgemini.training.arrays.level2;

import java.util.Scanner;

public class DigitFrequency {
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

        int[] frequency = new int[10];
        for (int i = 0; i < digits.length; i++) {
            frequency[digits[i]]++;
        }

        System.out.println("Digit frequencies:");
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) System.out.println(i + " occurs " + frequency[i] + " time(s)");
        }
        input.close();
    }
}
