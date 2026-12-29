package com.capgemini.training.arrays.level2;

import java.util.Scanner;

public class EmployeeBonus {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final int EMPLOYEE_COUNT = 10;
        double[] salary = new double[EMPLOYEE_COUNT];
        double[] serviceYears = new double[EMPLOYEE_COUNT];
        double[] bonus = new double[EMPLOYEE_COUNT];
        double[] newSalary = new double[EMPLOYEE_COUNT];
        double totalBonus = 0, totalOldSalary = 0, totalNewSalary = 0;

        // Read and validate salary and service years for every employee.
        for (int i = 0; i < EMPLOYEE_COUNT; i++) {
            System.out.println("Employee " + (i + 1));
            do {
                System.out.print("Enter salary: ");
                salary[i] = input.nextDouble();
                if (salary[i] <= 0) System.out.println("Salary must be positive.");
            } while (salary[i] <= 0);

            do {
                System.out.print("Enter years of service: ");
                serviceYears[i] = input.nextDouble();
                if (serviceYears[i] < 0) System.out.println("Years of service cannot be negative.");
            } while (serviceYears[i] < 0);
        }

        // Calculate each employee's bonus and revised salary.
        for (int i = 0; i < salary.length; i++) {
            double rate = serviceYears[i] > 5 ? 0.05 : 0.02;
            bonus[i] = salary[i] * rate;
            newSalary[i] = salary[i] + bonus[i];
            totalBonus += bonus[i];
            totalOldSalary += salary[i];
            totalNewSalary += newSalary[i];
        }

        System.out.printf("%n%-12s %-14s %-14s %-14s%n", "Employee", "Old Salary", "Bonus", "New Salary");
        for (int i = 0; i < salary.length; i++) {
            System.out.printf("%-12d %-14.2f %-14.2f %-14.2f%n",
                    i + 1, salary[i], bonus[i], newSalary[i]);
        }
        System.out.printf("Total old salary: %.2f%nTotal bonus: %.2f%nTotal new salary: %.2f%n",
                totalOldSalary, totalBonus, totalNewSalary);
        input.close();
    }
}
