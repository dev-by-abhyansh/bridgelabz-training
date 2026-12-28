package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

// Prints the factors of a positive integer using a for loop.
public class FactorsFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get a positive integer.
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("Please enter a positive integer.");
        } else {
            // A factor divides the number with no remainder.
            System.out.println("Factors of " + number + ":");
            for (int i = 1; i <= number; i++) {
                if (number % i == 0) {
                    System.out.println(i);
                }
            }
        }

        input.close();
    }
}
