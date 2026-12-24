package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

// Finds the greatest factor of a number other than the number itself.
public class GreatestFactorWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get a positive integer.
        System.out.print("Enter an integer greater than 1: ");
        int number = input.nextInt();

        if (number <= 1) {
            System.out.println("Please enter an integer greater than 1.");
        } else {
            int greatestFactor = 1;
            int counter = number - 1;

            // Search downward until the greatest factor is found.
            while (counter >= 1) {
                if (number % counter == 0) {
                    greatestFactor = counter;
                    break;
                }
                counter--;
            }

            System.out.println("Greatest factor of " + number
                    + " beside itself: " + greatestFactor);
        }

        input.close();
    }
}
