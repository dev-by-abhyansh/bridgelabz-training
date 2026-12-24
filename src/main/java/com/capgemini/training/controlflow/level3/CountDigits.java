package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

// Counts the digits in an integer.
public class CountDigits {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read the integer.
        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        // Work with the absolute value; zero has one digit.
        long remainingNumber = Math.abs((long) number);
        int count = 0;

        if (remainingNumber == 0) {
            count = 1;
        } else {
            // Remove one digit in each iteration.
            while (remainingNumber != 0) {
                remainingNumber = remainingNumber / 10;
                count++;
            }
        }

        System.out.println("Number of digits: " + count);
        input.close();
    }
}
