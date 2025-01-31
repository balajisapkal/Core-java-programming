package com.bridgelabz.leveltwojavaarray;

import java.util.Scanner;

public class CalculateBodyMassIndexUsingTwoDArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Take input for the number of persons
        int numberOfPersons;
        do {
            System.out.print("Enter the number of persons (must be > 0): ");
            numberOfPersons = scanner.nextInt();
        } while (numberOfPersons <= 0);

        // Define a 2D array to store weight, height, and BMI
        double[][] personData = new double[numberOfPersons][3];
        String[] weightStatus = new String[numberOfPersons];

        // Taking input for weight and height
        for (int i = 0; i < numberOfPersons; i++) {
            do {
                System.out.print("Enter height (in meters) for Person " + (i + 1) + ": ");
                personData[i][0] = scanner.nextDouble();
                if (personData[i][0] <= 0) {
                    System.out.println("Height must be a positive number. Try again.");
                }
            } while (personData[i][0] <= 0);

            do {
                System.out.print("Enter weight (in kg) for Person " + (i + 1) + ": ");
                personData[i][1] = scanner.nextDouble();
                if (personData[i][1] <= 0) {
                    System.out.println("Weight must be a positive number. Try again.");
                }
            } while (personData[i][1] <= 0);
        }

        // Calculate BMI and determine weight status
        for (int i = 0; i < numberOfPersons; i++) {
            personData[i][2] = personData[i][1] / (personData[i][0] * personData[i][0]); // BMI Calculation

            // Determine weight status
            if (personData[i][2] < 18.5) {
                weightStatus[i] = "Underweight";
            } else if (personData[i][2] < 24.9) {
                weightStatus[i] = "Normal Weight";
            } else if (personData[i][2] < 29.9) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        // Display Results
        System.out.println("\nBMI Results:");
        System.out.printf("%-10s %-10s %-10s %-15s\n", "Height(m)", "Weight(kg)", "BMI", "Weight Status");
        System.out.println("-------------------------------------------------");
        for (int i = 0; i < numberOfPersons; i++) {
            System.out.printf("%-10.2f %-10.2f %-10.2f %-15s\n",
                    personData[i][0], personData[i][1], personData[i][2], weightStatus[i]);
        }

        scanner.close();
    }
}
