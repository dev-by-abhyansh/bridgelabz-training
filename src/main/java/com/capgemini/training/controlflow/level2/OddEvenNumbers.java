package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

// Prints whether each number from 1 to N is odd or even.
public class OddEvenNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get and validate the limit.
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        if (number < 1) {
            System.out.println("Please enter a positive integer.");
        } else {
            // Check each number from 1 through the given limit.
            for (int i = 1; i <= number; i++) {
                if (i % 2 == 0) {
                    System.out.println(i + " is even.");
                } else {
                    System.out.println(i + " is odd.");
                }
            }
        }

        input.close();
    }
}
