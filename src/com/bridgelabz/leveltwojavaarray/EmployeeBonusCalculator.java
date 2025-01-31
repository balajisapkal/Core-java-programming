package com.bridgelabz.leveltwojavaarray;

import java.util.Scanner;

public class EmployeeBonusCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final int EMPLOYEE_COUNT = 10;
        double[] salaries = new double[EMPLOYEE_COUNT];
        int[] yearsOfService = new int[EMPLOYEE_COUNT];
        double[] bonuses = new double[EMPLOYEE_COUNT];
        double[] newSalaries = new double[EMPLOYEE_COUNT];

        double totalOldSalary = 0, totalBonus = 0, totalNewSalary = 0;

        // Taking input for salary and years of service
        for (int i = 0; i < EMPLOYEE_COUNT; i++) {
            while (true) {
                try {
                    System.out.print("Enter salary for Employee " + (i + 1) + ": ");
                    salaries[i] = Double.parseDouble(scanner.nextLine());

                    System.out.print("Enter years of service for Employee " + (i + 1) + ": ");
                    yearsOfService[i] = Integer.parseInt(scanner.nextLine());

                    // Validate input
                    if (salaries[i] <= 0 || yearsOfService[i] < 0) {
                        System.out.println("Invalid input! Salary must be positive and years of service cannot be negative. Try again.");
                        continue;
                    }
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input! Please enter valid numbers.");
                }
            }
        }

        // Calculating bonus, new salary and total amounts
        for (int i = 0; i < EMPLOYEE_COUNT; i++) {
            double bonusPercentage = (yearsOfService[i] > 5) ? 0.05 : 0.02;
            bonuses[i] = salaries[i] * bonusPercentage;
            newSalaries[i] = salaries[i] + bonuses[i];

            // Accumulate total amounts
            totalOldSalary += salaries[i];
            totalBonus += bonuses[i];
            totalNewSalary += newSalaries[i];
        }

        // Displaying results
        System.out.println("Employee Bonus Details:");
        for (int i = 0; i < EMPLOYEE_COUNT; i++) {
            System.out.printf("Employee %d: Old Salary = %.2f, Years of Service = %d, Bonus = %.2f, New Salary = %.2f\n",
                    (i + 1), salaries[i], yearsOfService[i], bonuses[i], newSalaries[i]);
        }

        // Printing total amounts
        System.out.println("Total Old Salary: " + totalOldSalary);
        System.out.println("Total Bonus Payout: " + totalBonus);
        System.out.println("Total New Salary: " + totalNewSalary);

        scanner.close();
    }
}

