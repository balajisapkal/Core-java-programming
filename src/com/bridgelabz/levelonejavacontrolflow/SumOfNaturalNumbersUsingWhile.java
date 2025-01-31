package com.bridgelabz.levelonejavacontrolflow;

import java.util.Scanner;

public class SumOfNaturalNumbersUsingWhile {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            // Take user input
            System.out.print("Enter a natural number (n): ");
            int inputNumber = scanner.nextInt();

            // Check if the input is a natural number (n > 0)
            if (inputNumber <= 0) {
                System.out.println("Please enter a positive natural number.");
            } else {
                // Compute sum using formula
                int sumOfNumbers = inputNumber * (inputNumber + 1) / 2;

                // Compute sum using while loop
                int sumWhileLoop = 0, i = 1;
                while (i <= inputNumber) {
                    sumWhileLoop += i;
                    i++;
                }

                // Display results
                System.out.println("Sum using formula: " + sumOfNumbers);
                System.out.println("Sum using while loop: " + sumWhileLoop);

                // Compare and validate
                if (sumOfNumbers == sumWhileLoop) {
                    System.out.println("Both computations match. The sum is correct!");
                } else {
                    System.out.println("There is a mismatch. Check the calculations.");
                }
            }
            scanner.close();
        }
    }


