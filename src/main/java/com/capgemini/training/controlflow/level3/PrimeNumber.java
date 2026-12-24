package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

// Checks whether an integer greater than 1 is prime.
public class PrimeNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read the number.
        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        boolean isPrime = number > 1;

        // Check whether any number from 2 to number - 1 divides it.
        for (int i = 2; i < number && isPrime; i++) {
            if (number % i == 0) {
                isPrime = false;
                break;
            }
        }

        if (isPrime) {
            System.out.println(number + " is a prime number.");
        } else {
            System.out.println(number + " is not a prime number.");
        }

        input.close();
    }
}
