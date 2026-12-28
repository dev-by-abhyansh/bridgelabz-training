package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

// Finds the youngest and tallest among Amar, Akbar, and Anthony.
public class YoungestAndTallestFriend {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read ages.
        System.out.print("Enter Amar's age: ");
        int amarAge = input.nextInt();
        System.out.print("Enter Akbar's age: ");
        int akbarAge = input.nextInt();
        System.out.print("Enter Anthony's age: ");
        int anthonyAge = input.nextInt();

        // Read heights.
        System.out.print("Enter Amar's height: ");
        double amarHeight = input.nextDouble();
        System.out.print("Enter Akbar's height: ");
        double akbarHeight = input.nextDouble();
        System.out.print("Enter Anthony's height: ");
        double anthonyHeight = input.nextDouble();

        if (amarAge < 0 || akbarAge < 0 || anthonyAge < 0
                || amarHeight < 0 || akbarHeight < 0 || anthonyHeight < 0) {
            System.out.println("Please enter non-negative ages and heights.");
        } else {
            // Find the minimum age.
            int youngestAge = Math.min(amarAge, Math.min(akbarAge, anthonyAge));
            System.out.print("Youngest friend(s): ");
            if (amarAge == youngestAge) System.out.print("Amar ");
            if (akbarAge == youngestAge) System.out.print("Akbar ");
            if (anthonyAge == youngestAge) System.out.print("Anthony ");

            // Find the maximum height.
            double tallestHeight = Math.max(amarHeight, Math.max(akbarHeight, anthonyHeight));
            System.out.print("\\nTallest friend(s): ");
            if (amarHeight == tallestHeight) System.out.print("Amar ");
            if (akbarHeight == tallestHeight) System.out.print("Akbar ");
            if (anthonyHeight == tallestHeight) System.out.print("Anthony ");
            System.out.println();
        }

        input.close();
    }
}
