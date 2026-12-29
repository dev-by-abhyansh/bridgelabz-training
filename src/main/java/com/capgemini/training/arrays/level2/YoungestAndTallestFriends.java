package com.capgemini.training.arrays.level2;

import java.util.Scanner;

public class YoungestAndTallestFriends {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[names.length];
        double[] heights = new double[names.length];

        // Read and validate age and height for each friend.
        for (int i = 0; i < names.length; i++) {
            System.out.print("Enter " + names[i] + "'s age: ");
            ages[i] = input.nextInt();
            while (ages[i] <= 0) {
                System.out.print("Enter a valid positive age: ");
                ages[i] = input.nextInt();
            }
            System.out.print("Enter " + names[i] + "'s height in cm: ");
            heights[i] = input.nextDouble();
            while (heights[i] <= 0) {
                System.out.print("Enter a valid positive height: ");
                heights[i] = input.nextDouble();
            }
        }

        int youngest = 0, tallest = 0;
        for (int i = 1; i < names.length; i++) {
            if (ages[i] < ages[youngest]) youngest = i;
            if (heights[i] > heights[tallest]) tallest = i;
        }
        System.out.println("Youngest friend: " + names[youngest] + " (" + ages[youngest] + " years)");
        System.out.println("Tallest friend: " + names[tallest] + " (" + heights[tallest] + " cm)");
        input.close();
    }
}
