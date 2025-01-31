package com.bridgelabz.levelonejavaarray;

import java.util.Scanner;

public class FizzBuzzProgram {
    public static void main(String[] args) {
        // Taking user input
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");

        // Validating user input
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input! Please enter a positive integer.");
            return;
        }

        int number = scanner.nextInt();
        if (number <= 0) {
            System.out.println("Invalid input! Please enter a positive integer greater than zero.");
            return;
        }

        // Creating an array to store the FizzBuzz results
        String[] fizzBuzzArray = new String[number];

        // Looping through numbers and assigning values
        for (int i = 1; i <= number; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                fizzBuzzArray[i - 1] = "FizzBuzz";
            } else if (i % 3 == 0) {
                fizzBuzzArray[i - 1] = "Fizz";
            } else if (i % 5 == 0) {
                fizzBuzzArray[i - 1] = "Buzz";
            } else {
                fizzBuzzArray[i - 1] = String.valueOf(i);
            }
        }

        // Displaying the results
        for (int i = 0; i < number; i++) {
            System.out.println("Position " + (i + 1) + " = " + fizzBuzzArray[i]);
        }

        // Closing the scanner
        scanner.close();
    }
}

