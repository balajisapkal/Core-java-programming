package com.bridgelabz.leveltwojavaarray;

import java.util.Scanner;

public class LargestAndSecondLargest {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int inputNumber = scan.nextInt();
        int maxDigit = 10;
        int[] digit = new int[maxDigit];
        int index = 0;
        while(inputNumber != 0)
        {
            if(index == maxDigit)
            {
                break;
            }
            digit[index] = inputNumber % 10;
            inputNumber = inputNumber/10;
            index++;
        }
        // Variables to store largest and second-largest digits
        int largest = 0;
        int secondLargest = 0;

        // Loop through the array to find the largest and second-largest digits
        for (int i = 0; i < index; i++) {
            if (digit[i] > largest) {
                secondLargest = largest;
                largest = digit[i];
            } else if (digit[i] > secondLargest && digit[i] != largest) {
                secondLargest = digit[i];
            }
        }

        // Display the results
        System.out.println("Largest digit: " + largest);
        if (secondLargest != -1) {
            System.out.println("Second largest digit: " + secondLargest);
        } else {
            System.out.println("No second largest digit found.");
        }
    }
}
