package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

// Calculates a 5% bonus for employees with more than five years of service.
public class EmployeeBonus {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read salary and years of service.
        System.out.print("Enter employee salary: ");
        double salary = input.nextDouble();

        System.out.print("Enter years of service: ");
        int yearsOfService = input.nextInt();

        // Calculate the bonus when the eligibility condition is met.
        double bonus = 0;
        if (salary >= 0 && yearsOfService > 5) {
            bonus = salary * 0.05;
        }

        if (salary < 0 || yearsOfService < 0) {
            System.out.println("Please enter valid non-negative values.");
        } else {
            System.out.println("Bonus amount: " + bonus);
        }

        input.close();
    }
}
