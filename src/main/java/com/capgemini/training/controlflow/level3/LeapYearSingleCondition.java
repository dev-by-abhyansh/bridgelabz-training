package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

// Checks whether a year is a leap year using one condition with && and ||.
public class LeapYearSingleCondition {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read the year.
        System.out.print("Enter a year: ");
        int year = input.nextInt();

        // Apply the Gregorian leap-year rule in a single if condition.
        if (year >= 1582 && (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0))) {
            System.out.println(year + " is a Leap Year.");
        } else if (year < 1582) {
            System.out.println("Enter a year greater than or equal to 1582.");
        } else {
            System.out.println(year + " is not a Leap Year.");
        }

        input.close();
    }
}
