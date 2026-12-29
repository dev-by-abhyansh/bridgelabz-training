package com.capgemini.training.arrays.level2;

import java.util.Scanner;

public class LargestAndSecondLargestDigit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative number: ");
        long number = input.nextLong();
        if (number < 0) {
            System.err.println("Invalid number.");
            input.close();
            return;
        }

        // Store at most ten digits, as specified in this exercise.
        final int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;
        if (number == 0) digits[index++] = 0;
        while (number != 0 && index < maxDigit) {
            digits[index++] = (int) (number % 10);
            number /= 10;
        }

        int largest = -1, secondLargest = -1;
        for (int i = 0; i < index; i++) {
            int digit = digits[i];
            if (digit > largest) {
                secondLargest = largest;
                largest = digit;
            } else if (digit < largest && digit > secondLargest) {
                secondLargest = digit;
            }
        }
        System.out.println("Largest digit: " + largest);
        if (secondLargest == -1) System.out.println("No distinct second-largest digit.");
        else System.out.println("Second-largest digit: " + secondLargest);
        input.close();
    }
}
