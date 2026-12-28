package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

public class IntOperation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter integer a: ");
        int a = input.nextInt();
        System.out.print("Enter integer b (non-zero): ");
        int b = input.nextInt();
        System.out.print("Enter integer c: ");
        int c = input.nextInt();

        if (b != 0) {
            int result1 = a + b * c;
            int result2 = a * b + c;
            int result3 = c + a / b;
            int result4 = a % b + c;
            System.out.println("The results of Int Operations are " + result1 + ", " + result2
                    + ", " + result3 + " and " + result4);
        } else {
            System.out.println("b must not be zero because the expressions contain division and modulus by b.");
        }
        input.close();
    }
}
