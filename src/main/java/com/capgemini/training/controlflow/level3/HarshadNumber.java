package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

// Checks whether a positive integer is divisible by the sum of its digits.
public class HarshadNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read the number.
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("Please enter a positive integer.");
        } else {
            int originalNumber = number;
            int sum = 0;

            // Add each digit to the digit sum.
            while (number != 0) {
                int digit = number % 10;
                sum += digit;
                number = number / 10;
            }

            // A Harshad number is divisible by its digit sum.
            if (originalNumber % sum == 0) {
                System.out.println(originalNumber + " is a Harshad Number.");
            } else {
                System.out.println(originalNumber + " is not a Harshad Number.");
            }
        }

        input.close();
    }
}
