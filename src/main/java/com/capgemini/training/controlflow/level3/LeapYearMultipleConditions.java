package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

// Checks whether a year is a leap year using multiple if-else statements.
public class LeapYearMultipleConditions {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read the year.
        System.out.print("Enter a year: ");
        int year = input.nextInt();

        // The Gregorian calendar rule applies from 1582.
        if (year < 1582) {
            System.out.println("Enter a year greater than or equal to 1582.");
        } else if (year % 400 == 0) {
            System.out.println(year + " is a Leap Year.");
        } else if (year % 100 == 0) {
            System.out.println(year + " is not a Leap Year.");
        } else if (year % 4 == 0) {
            System.out.println(year + " is a Leap Year.");
        } else {
            System.out.println(year + " is not a Leap Year.");
        }

        input.close();
    }
}
