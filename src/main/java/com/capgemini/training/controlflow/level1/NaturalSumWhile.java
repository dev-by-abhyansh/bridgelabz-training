package com.capgemini.training.controlflow.level1;
import java.util.Scanner;
public class NaturalSumWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        if (number > 0) {
            int formulaSum = number * (number + 1) / 2;
            int sum = 0, i = 1;
            while (i <= number) { sum += i; i++; }
            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using while loop: " + sum);
            System.out.println("Both results are equal: " + (formulaSum == sum));
        } else System.out.println("Enter a positive integer.");
        input.close();
    }
}
