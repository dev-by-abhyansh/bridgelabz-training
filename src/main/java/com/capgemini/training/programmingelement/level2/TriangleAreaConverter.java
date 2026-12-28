package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

public class TriangleAreaConverter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double centimetersPerInch = 2.54;

        System.out.print("Enter triangle base in cm: ");
        double baseCm = input.nextDouble();
        System.out.print("Enter triangle height in cm: ");
        double heightCm = input.nextDouble();

        double areaSquareCm = 0.5 * baseCm * heightCm;
        double squareCentimetersPerSquareInch = centimetersPerInch * centimetersPerInch;
        double areaSquareInches = areaSquareCm / squareCentimetersPerSquareInch;

        System.out.println("The Area of the triangle in sq in is " + areaSquareInches
                + " and sq cm is " + areaSquareCm);
        input.close();
    }
}
