package com.bridgelabz.leveltwojavaarray;

import java.util.Scanner;

public class DigitFrequency {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Take input for the number
        System.out.print("Enter a number: ");
        long number = scanner.nextLong();

        // Convert the number to a string to easily extract each digit
        String numStr = String.valueOf(number);

        // Create an array to store the frequency of each digit (0-9)
        int[] frequency = new int[10];

        // Loop through each digit in the number string
        for (int i = 0; i < numStr.length(); i++) {
            char digitChar = numStr.charAt(i);
            int digit = Character.getNumericValue(digitChar); // Convert char to int
            frequency[digit]++;
        }

        // Display the frequency of each digit (0 to 9)
        System.out.println("\nDigit Frequency:");
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) {
                System.out.println("Digit " + i + ": " + frequency[i]);
            }
        }

        scanner.close();
    }
}

