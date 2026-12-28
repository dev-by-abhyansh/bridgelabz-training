package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

public class HeightConverter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double centimetersPerInch = 2.54;
        int inchesPerFoot = 12;

        System.out.print("Enter your height in centimeters: ");
        double heightCm = input.nextDouble();
        double totalInches = heightCm / centimetersPerInch;
        int feet = (int) (totalInches / inchesPerFoot);
        double remainingInches = totalInches - (feet * inchesPerFoot);

        System.out.println("Your Height in cm is " + heightCm + " while in feet is " + feet
                + " and remaining inches is " + remainingInches);
        input.close();
    }
}
