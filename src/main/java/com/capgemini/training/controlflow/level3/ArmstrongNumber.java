package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

// Checks an Armstrong number using the sum of the cubes of its digits.
public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read the number and preserve its original value.
        System.out.print("Enter a non-negative integer: ");
        int number = input.nextInt();
        int originalNumber = number;
        int sum = 0;

        if (number < 0) {
            System.out.println("Please enter a non-negative integer.");
        } else {
            // Extract each digit and add its cube to the sum.
            while (originalNumber != 0) {
                int digit = originalNumber % 10;
                sum += digit * digit * digit;
                originalNumber = originalNumber / 10;
            }

            // Compare the sum of cubes with the original number.
            if (sum == number) {
                System.out.println(number + " is an Armstrong number.");
            } else {
                System.out.println(number + " is not an Armstrong number.");
            }
        }

        input.close();
    }
}
