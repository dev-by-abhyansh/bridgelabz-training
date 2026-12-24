package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

// Calculates BMI and classifies it using standard adult BMI categories.
public class CalculateBMI {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read weight in kilograms and height in centimetres.
        System.out.print("Enter weight in kg: ");
        double weight = input.nextDouble();
        System.out.print("Enter height in cm: ");
        double heightCm = input.nextDouble();

        if (weight <= 0 || heightCm <= 0) {
            System.out.println("Weight and height must be greater than zero.");
        } else {
            // Convert height to metres before applying the BMI formula.
            double heightMetres = heightCm / 100.0;
            double bmi = weight / (heightMetres * heightMetres);
            String status;

            // Standard WHO adult BMI categories.
            if (bmi < 18.5) {
                status = "Underweight";
            } else if (bmi < 25.0) {
                status = "Normal weight";
            } else if (bmi < 30.0) {
                status = "Overweight";
            } else {
                status = "Obese";
            }

            System.out.printf("BMI: %.2f%n", bmi);
            System.out.println("Weight status: " + status);
        }

        input.close();
    }
}
