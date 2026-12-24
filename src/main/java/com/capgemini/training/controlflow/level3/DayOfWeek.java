package com.capgemini.training.controlflow.level3;

import java.time.DateTimeException;
import java.time.LocalDate;

// Calculates the weekday using the Gregorian calendar formula in the assignment.
public class DayOfWeek {
    public static void main(String[] args) {
        // The program expects month, day, and year as command-line arguments.
        if (args.length != 3) {
            System.out.println("Usage: java DayOfWeek <month> <day> <year>");
            return;
        }

        try {
            int month = Integer.parseInt(args[0]);
            int day = Integer.parseInt(args[1]);
            int year = Integer.parseInt(args[2]);

            // Validate that the supplied date exists.
            LocalDate.of(year, month, day);

            // Apply the exact Gregorian calendar formula from the assignment.
            int y0 = year - (14 - month) / 12;
            int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;
            int m0 = month + 12 * ((14 - month) / 12) - 2;
            int d0 = (day + x + (31 * m0) / 12) % 7;

            String[] weekdays = {
                "Sunday", "Monday", "Tuesday", "Wednesday",
                "Thursday", "Friday", "Saturday"
            };

            System.out.println("Day number: " + d0);
            System.out.println("Day of week: " + weekdays[d0]);
        } catch (NumberFormatException exception) {
            System.out.println("Month, day, and year must be integers.");
        } catch (DateTimeException exception) {
            System.out.println("Please enter a valid Gregorian calendar date.");
        }
    }
}
