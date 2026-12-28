package com.capgemini.training.programmingelement.level1;

public class AveragePCM {
    public static void main(String[] args) {
        int mathsMarks = 94;
        int physicsMarks = 95;
        int chemistryMarks = 96;
        int numberOfSubjects = 3;
        double averageMarks = (mathsMarks + physicsMarks + chemistryMarks) / (double) numberOfSubjects;
        double averagePercentage = averageMarks; // Each subject is out of 100.

        System.out.println("Sam's average mark in PCM is " + averageMarks);
        System.out.println("Sam's average percentage in PCM is " + averagePercentage + "%");
    }
}
