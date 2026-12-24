package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

// Calculates number raised to power using a for loop.
public class PowerFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read the base and a non-negative exponent.
        System.out.print("Enter the number: ");
        int number = input.nextInt();
        System.out.print("Enter the power (non-negative integer): ");
        int power = input.nextInt();

        if (power < 0) {
            System.out.println("Please enter a non-negative power.");
        } else {
            // Multiply the base by itself the required number of times.
            long result = 1;
            for (int i = 1; i <= power; i++) {
                result *= number;
            }
            System.out.println(number + " raised to power " + power + " = " + result);
        }

        input.close();
    }
}
