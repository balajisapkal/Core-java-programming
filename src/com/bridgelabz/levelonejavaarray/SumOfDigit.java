package com.bridgelabz.levelonejavaarray;

import java.util.Scanner;

public class SumOfDigit {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a Number :");
        int inputNumber = scan.nextInt();
        int count=0;
        int sumOfDigit =0;
        int temp = inputNumber;
        while (temp > 0)
        {
            count++;
            temp = temp /10;
        }
        int[] arr = new int[count];
        for(int i=0;i<arr.length;i++)
        {
            arr[i] = inputNumber % 10;
            inputNumber = inputNumber /10;
            System.out.println(arr[i]);
        }
        for(int i=0;i<arr.length;i++)
        {
            sumOfDigit = sumOfDigit + arr[i];
        }
        System.out.println("Sum of the digit of an array is : "+sumOfDigit);
    }
}
