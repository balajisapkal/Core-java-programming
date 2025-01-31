package com.bridgelabz.levelthreejavamethods;

import java.util.Scanner;

public class NumberCheckerToPerformOpertions {
    public static int[] findFactors(int number) {
        // First loop: Count the number of factors
        int count = 0;
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                count++;
            }
        }

        // Create an array to store the factors
        int[] factors = new int[count];

        // Second loop: Find the factors and store them in the array
        int index = 0;
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                factors[index++] = i;
            }
        }

        return factors;
    }
    public static int findGreaterFactor(int[] arr)
    {
        int max = arr[0];
        for(int i =0;i< arr.length;i++)
        {
            if(arr[i] > max)
            {
                max = arr[i];
            }
        }
        return max;
    }
    public static int findSum(int[] arr)
    {
        int sum =0;
        for(int i =0;i<arr.length;i++)
        {
            sum = sum + arr[i];
        }
        return sum;
    }

    public static void main(String args[])
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int inputNumber = scan.nextInt();
       // factor of given number
        int[] arr = findFactors(inputNumber);
        for(int fact : arr)
        {
            System.out.println(fact);
        }
        // find the graeater factor of number
        System.out.println("Graetest factor from an array is : "+findGreaterFactor(arr));
        // find the sum of factors
    }
}
