package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

public class SquareSideFromPerimeter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter square perimeter: ");
        double perimeter = input.nextDouble();
        double numberOfSides = 4.0;
        double sideLength = perimeter / numberOfSides;

        System.out.println("The length of the side is " + sideLength
                + " whose perimeter is " + perimeter);
        input.close();
    }
}
