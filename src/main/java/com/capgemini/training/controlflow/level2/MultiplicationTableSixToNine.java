package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

// Prints the multiplication table of a number from 6 through 9.
public class MultiplicationTableSixToNine {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get the number.
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Print the table for multipliers 6, 7, 8, and 9.
        for (int i = 6; i <= 9; i++) {
            System.out.println(number + " * " + i + " = " + (number * i));
        }

        input.close();
    }
}
