package com.bridgelabz.leveltwojavaarray;

import java.util.Scanner;

public class CalculateBodyMassIndex {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Take input for the number of persons
        int personCount;
        do {
            System.out.print("Enter the number of persons (must be > 0): ");
            personCount = scanner.nextInt();
        } while (personCount <= 0);

        // Declare arrays to store height, weight, BMI, and weight status
        double[] heights = new double[personCount];
        double[] weights = new double[personCount];
        double[] bmiValues = new double[personCount];
        String[] weightStatus = new String[personCount];

        // Taking input for weight and height
        for (int i = 0; i < personCount; i++) {
            do {
                System.out.print("Enter height (in meters) for Person " + (i + 1) + ": ");
                heights[i] = scanner.nextDouble();
                if (heights[i] <= 0) {
                    System.out.println("Height must be a positive number. Try again.");
                }
            } while (heights[i] <= 0);

            do {
                System.out.print("Enter weight (in kg) for Person " + (i + 1) + ": ");
                weights[i] = scanner.nextDouble();
                if (weights[i] <= 0) {
                    System.out.println("Weight must be a positive number. Try again.");
                }
            } while (weights[i] <= 0);
        }

        // Calculate BMI and determine weight status
        for (int i = 0; i < personCount; i++) {
            bmiValues[i] = weights[i] / (heights[i] * heights[i]);

            // Determine weight status
            if (bmiValues[i] < 18.5) {
                weightStatus[i] = "Underweight";
            } else if (bmiValues[i] < 24.9) {
                weightStatus[i] = "Normal Weight";
            } else if (bmiValues[i] < 29.9) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        // Display Results
        System.out.println("BMI Results:");
        for (int i = 0; i < personCount; i++) {
            System.out.printf("%-10.2f %-10.2f %-10.2f %-15s\n",
                    heights[i], weights[i], bmiValues[i], weightStatus[i]);
        }

        scanner.close();
    }
}
