package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

// Checks whether the sum of proper divisors is greater than the number.
public class AbundantNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read a positive integer.
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("Please enter a positive integer.");
        } else {
            int sum = 0;

            // Add every proper divisor (excluding the number itself).
            for (int i = 1; i < number; i++) {
                if (number % i == 0) {
                    sum += i;
                }
            }

            // Compare the divisor sum with the original number.
            if (sum > number) {
                System.out.println(number + " is an Abundant Number.");
            } else {
                System.out.println(number + " is not an Abundant Number.");
            }
        }

        input.close();
    }
}
