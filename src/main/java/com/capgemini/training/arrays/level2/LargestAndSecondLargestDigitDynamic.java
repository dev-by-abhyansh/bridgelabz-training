package com.capgemini.training.arrays.level2;

import java.util.Scanner;

public class LargestAndSecondLargestDigitDynamic {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a non-negative number: ");
        long number = input.nextLong();
        if (number < 0) {
            System.err.println("Invalid number.");
            input.close();
            return;
        }

        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;
        if (number == 0) digits[index++] = 0;

        // Expand the array by ten slots whenever it becomes full.
        while (number != 0) {
            if (index == maxDigit) {
                maxDigit += 10;
                int[] temp = new int[maxDigit];
                for (int i = 0; i < digits.length; i++) temp[i] = digits[i];
                digits = temp;
            }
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
