package com.capgemini.training.arrays.level2;

import java.util.Scanner;

public class BMIUsingTwoDimensionalArray {
    private static String getWeightStatus(double bmi) {
        // Common BMI categories: the exercise PDF refers to a table but its values are not legible.
        if (bmi < 18.5) return "Underweight";
        if (bmi < 25.0) return "Normal";
        if (bmi < 30.0) return "Overweight";
        return "Obese";
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of persons: ");
        int number = input.nextInt();
        while (number <= 0) {
            System.out.print("Enter a positive number of persons: ");
            number = input.nextInt();
        }

        // Columns: 0 = weight in kg, 1 = height in metres, 2 = BMI.
        double[][] personData = new double[number][3];
        String[] weightStatus = new String[number];

        for (int i = 0; i < number; i++) {
            do {
                System.out.print("Person " + (i + 1) + " weight (kg): ");
                personData[i][0] = input.nextDouble();
            } while (personData[i][0] <= 0);
            do {
                System.out.print("Person " + (i + 1) + " height (metres): ");
                personData[i][1] = input.nextDouble();
            } while (personData[i][1] <= 0);
        }

        for (int i = 0; i < number; i++) {
            personData[i][2] = personData[i][0] / (personData[i][1] * personData[i][1]);
            weightStatus[i] = getWeightStatus(personData[i][2]);
        }

        System.out.printf("%-10s %-12s %-12s %-12s %-14s%n",
                "Person", "Height(m)", "Weight(kg)", "BMI", "Status");
        for (int i = 0; i < number; i++) {
            System.out.printf("%-10d %-12.2f %-12.2f %-12.2f %-14s%n",
                    i + 1, personData[i][1], personData[i][0], personData[i][2], weightStatus[i]);
        }
        input.close();
    }
}
