package com.bridgelabz.leveltwojavamethods;

import java.util.Arrays;

public class RandomNumberStats {
    // Method to generate an array of 4-digit random numbers
    public static int[] generate4DigitRandomArray(int size) {
        int[] numbers = new int[size];
        for (int i = 0; i < size; i++) {
            numbers[i] = (int) (Math.random() * 9000) + 1000; // Generates a random 4-digit number (1000 - 9999)
        }
        return numbers;
    }

    // Method to find average, min, and max in an array
    public static double[] findAverageMinMax(int[] numbers) {
        int min = numbers[0], max = numbers[0], sum = 0;
        for (int num : numbers) {
            sum += num;
            min = Math.min(min, num);
            max = Math.max(max, num);
        }
        double average = (double) sum / numbers.length;
        return new double[]{average, min, max}; // Returning array with average, min, and max
    }
    public static void main(String[] args) {
        int size = 5;

        // Generate an array of 4-digit random numbers
        int[] randomNumbers = generate4DigitRandomArray(size);

        // Calculate average, min, and max
        double[] results = findAverageMinMax(randomNumbers);

        // Display the results
        System.out.println("Generated 4-digit random numbers: " + Arrays.toString(randomNumbers));
        System.out.println("Average: " + results[0]);
        System.out.println("Minimum: " + (int) results[1]);
        System.out.println("Maximum: " + (int) results[2]);
    }
}

