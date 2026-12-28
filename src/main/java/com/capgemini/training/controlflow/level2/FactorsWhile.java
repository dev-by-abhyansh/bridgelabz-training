package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

// Prints the factors of a positive integer using a while loop.
public class FactorsWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get a positive integer.
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("Please enter a positive integer.");
        } else {
            // Check each possible factor.
            System.out.println("Factors of " + number + ":");
            int counter = 1;
            while (counter <= number) {
                if (number % counter == 0) {
                    System.out.println(counter);
                }
                counter++;
            }
        }

        input.close();
    }
}
