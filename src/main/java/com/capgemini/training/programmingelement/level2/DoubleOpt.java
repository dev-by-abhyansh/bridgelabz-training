package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

public class DoubleOpt {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter double a: ");
        double a = input.nextDouble();
        System.out.print("Enter double b (non-zero): ");
        double b = input.nextDouble();
        System.out.print("Enter double c: ");
        double c = input.nextDouble();

        if (b != 0.0) {
            double result1 = a + b * c;
            double result2 = a * b + c;
            double result3 = c + a / b;
            double result4 = a % b + c;
            System.out.println("The results of Double Operations are " + result1 + ", " + result2
                    + ", " + result3 + " and " + result4);
        } else {
            System.out.println("b must not be zero because the expressions contain division and modulus by b.");
        }
        input.close();
    }
}
