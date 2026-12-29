package com.capgemini.training.arrays.level2;

import java.util.Scanner;

public class BMIUsingArrays {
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

        double[] weight = new double[number];
        double[] height = new double[number];
        double[] bmi = new double[number];
        String[] weightStatus = new String[number];

        // Read positive weight and height values.
        for (int i = 0; i < number; i++) {
            do {
                System.out.print("Person " + (i + 1) + " weight (kg): ");
                weight[i] = input.nextDouble();
            } while (weight[i] <= 0);
            do {
                System.out.print("Person " + (i + 1) + " height (metres): ");
                height[i] = input.nextDouble();
            } while (height[i] <= 0);
        }

        // Calculate BMI and classify each person.
        for (int i = 0; i < number; i++) {
            bmi[i] = weight[i] / (height[i] * height[i]);
            weightStatus[i] = getWeightStatus(bmi[i]);
        }

        System.out.printf("%-10s %-12s %-12s %-12s%n", "Person", "Height(m)", "Weight(kg)", "BMI / Status");
        for (int i = 0; i < number; i++) {
            System.out.printf("%-10d %-12.2f %-12.2f %-5.2f %s%n",
                    i + 1, height[i], weight[i], bmi[i], weightStatus[i]);
        }
        input.close();
    }
}
