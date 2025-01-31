package com.bridgelabz.leveltwojavaarray;

import java.util.Scanner;

public class LargestAndSecondLargestNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Taking user input
        System.out.print("Enter a positive number: ");
        int number = scanner.nextInt();

        if (number <= 0) {
            System.out.println("Invalid input! Please enter a positive integer.");
            return;
        }

        // Define an array with initial size of maxDigit = 10
        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;

        // Extract digits and store in the array
        while (number != 0) {
            if (index == maxDigit) {
                // Increase the size of maxDigit by 10
                maxDigit += 10;
                int[] tempArray = new int[maxDigit];

                // Copy elements from the old array to the new array
                System.arraycopy(digits, 0, tempArray, 0, index);
                digits = tempArray; // Assign new larger array to digits
            }

            digits[index] = number % 10; // Get last digit
            number /= 10; // Remove last digit
            index++;
        }

        // Finding largest and second largest
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest && digits[i] != largest) {
                secondLargest = digits[i];
            }
        }

        // Display the extracted digits
        System.out.print("Extracted digits: ");
        for (int i = index - 1; i >= 0; i--) {
            System.out.print(digits[i] + " ");
        }

        System.out.println("\nLargest digit: " + largest);
        if (secondLargest != Integer.MIN_VALUE) {
            System.out.println("Second largest digit: " + secondLargest);
        } else {
            System.out.println("No second largest digit found (all digits are the same).");
        }

        scanner.close();
    }
}
