package com.bridgelabz.leveltwojavamethods;

import java.util.Scanner;

public class BMICalculator {
    // Method to calculate BMI
    public static double calculateBMI(double weight, double heightCm) {
        double heightMeters = heightCm / 100; // Convert cm to meters
        return weight / (heightMeters * heightMeters); // BMI formula
    }

    // Method to determine BMI status
    public static String getBMIStatus(double bmi) {
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi >= 18.5 && bmi < 24.9) {
            return "Normal weight";
        } else if (bmi >= 25 && bmi < 29.9) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[][] bmiData = new double[10][3]; // 10 rows (persons) & 3 columns (weight, height, BMI)
        String[] bmiStatus = new String[10];

        // Taking user input for weight and height
        System.out.println("Enter the weight (kg) and height (cm) of 10 team members:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Person " + (i + 1) + " Weight (kg): ");
            bmiData[i][0] = scanner.nextDouble(); // Store weight

            System.out.print("Person " + (i + 1) + " Height (cm): ");
            bmiData[i][1] = scanner.nextDouble(); // Store height

            // Calculate BMI and store it
            bmiData[i][2] = calculateBMI(bmiData[i][0], bmiData[i][1]);
            bmiStatus[i] = getBMIStatus(bmiData[i][2]);
        }

        // Display results
        System.out.println("\nTeam Members' BMI Details:");
        System.out.printf("%-10s %-10s %-10s %-15s\n", "Weight(kg)", "Height(cm)", "BMI", "Status");
        for (int i = 0; i < 10; i++) {
            System.out.printf("%-10.2f %-10.2f %-10.2f %-15s\n", bmiData[i][0], bmiData[i][1], bmiData[i][2], bmiStatus[i]);
        }

        scanner.close();
    }
}

