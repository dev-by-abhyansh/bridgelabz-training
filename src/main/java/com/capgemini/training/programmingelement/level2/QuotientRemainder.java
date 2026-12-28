package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

public class QuotientRemainder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first integer: ");
        int number1 = input.nextInt();
        System.out.print("Enter second integer: ");
        int number2 = input.nextInt();

        if (number2 != 0) {
            int quotient = number1 / number2;
            int remainder = number1 % number2;
            System.out.println("The Quotient is " + quotient + " and Remainder is " + remainder
                    + " of two numbers " + number1 + " and " + number2);
        } else {
            System.out.println("The second number cannot be zero for division or remainder.");
        }
        input.close();
    }
}
