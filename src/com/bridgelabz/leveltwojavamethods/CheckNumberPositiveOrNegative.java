package com.bridgelabz.leveltwojavamethods;

import java.util.Scanner;

public class CheckNumberPositiveOrNegative {
    // Method to check if a number is positive
    public static boolean isPositive(int num) {
        return num >= 0;
    }

    // Method to check if a number is even
    public static boolean isEven(int num) {
        return num % 2 == 0;
    }

    // Method to compare two numbers
    public static int compare(int num1, int num2) {
        return Integer.compare(num1, num2);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[5];

        // Taking user input for 5 numbers
        System.out.println("Enter 5 numbers:");
        for (int i = 0; i < 5; i++) {
            numbers[i] = scanner.nextInt();
        }

        // Checking each number for positive/negative and even/odd
        for (int num : numbers) {
            if (isPositive(num)) {
                System.out.print(num + " is Positive and ");
                if (isEven(num)) {
                    System.out.println("Even.");
                } else {
                    System.out.println("Odd.");
                }
            } else {
                System.out.println(num + " is Negative.");
            }
        }
        // Comparing the first and last elements
        int comparisonResult = compare(numbers[0], numbers[4]);
        if (comparisonResult > 0) {
            System.out.println("\nFirst number is greater than the last number.");
        } else if (comparisonResult < 0) {
            System.out.println("\nFirst number is less than the last number.");
        } else {
            System.out.println("\nFirst and last numbers are equal.");
        }

        scanner.close();
    }
}
