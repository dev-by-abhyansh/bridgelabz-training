package com.capgemini.training.arrays.level2;

import java.util.Scanner;

public class StudentGradesUsingTwoDimensionalArray {
    private static String calculateGrade(double percentage) {
        if (percentage >= 80) return "A";
        if (percentage >= 70) return "B";
        if (percentage >= 60) return "C";
        if (percentage >= 50) return "D";
        if (percentage >= 40) return "E";
        return "R";
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int number = input.nextInt();
        while (number <= 0) {
            System.out.print("Enter a positive number of students: ");
            number = input.nextInt();
        }

        String[] subjects = {"Physics", "Chemistry", "Maths"};
        double[][] marks = new double[number][3];
        double[] percentage = new double[number];
        String[] grade = new String[number];

        // Store each student's three subject marks in one row.
        for (int i = 0; i < marks.length; i++) {
            for (int j = 0; j < marks[i].length; j++) {
                do {
                    System.out.print("Student " + (i + 1) + " " + subjects[j] + " marks (0-100): ");
                    marks[i][j] = input.nextDouble();
                } while (marks[i][j] < 0 || marks[i][j] > 100);
            }
        }

        // Compute each student's percentage and grade.
        for (int i = 0; i < marks.length; i++) {
            double total = 0;
            for (int j = 0; j < marks[i].length; j++) total += marks[i][j];
            percentage[i] = total / marks[i].length;
            grade[i] = calculateGrade(percentage[i]);
        }

        for (int i = 0; i < marks.length; i++) {
            System.out.printf("%nStudent %d: Physics=%.2f, Chemistry=%.2f, Maths=%.2f, Percentage=%.2f%%, Grade=%s%n",
                    i + 1, marks[i][0], marks[i][1], marks[i][2], percentage[i], grade[i]);
        }
        input.close();
    }
}
