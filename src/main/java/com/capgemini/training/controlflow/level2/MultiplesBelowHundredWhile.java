package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

// Prints all positive multiples of the entered number below 100 using a while loop.
public class MultiplesBelowHundredWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // The number must be positive and less than 100.
        System.out.print("Enter a positive integer less than 100: ");
        int number = input.nextInt();

        if (number <= 0 || number >= 100) {
            System.out.println("Please enter a positive integer less than 100.");
        } else {
            // Print the multiples that are strictly below 100.
            int multiple = number;
            while (multiple < 100) {
                System.out.println(multiple);
                multiple += number;
            }
        }

        input.close();
    }
}
