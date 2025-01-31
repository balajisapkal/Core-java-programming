package com.bridgelabz.levelthreejavamethods;

import java.util.Scanner;

public class NumberCheckerToPerformNumberOperation {
    public static int countDigit(int n)
    {
        int count = 0;
        while (n != 0)
        {
            n = n /10;
            count++;
        }
        return count;
    }
    public static int finSumDigit(int[] arr)
    {
        int sumOfDigit = 0;
        for(int i =0;i<arr.length;i++)
        {
            sumOfDigit = sumOfDigit + arr[i];
        }
        return sumOfDigit;
    }
    public static double sumOfSquareOfDigits(int[] arr)
    {
        double sum = 0;
        for(int i =0;i<arr.length;i++)
        {
            double square = Math.pow(arr[i],2);
            sum = sum + square;
        }
        return sum;
    }
    public static boolean checkHarshadNumber(int[] arr, int n)
    {
        int sum = finSumDigit(arr);
        boolean isHarshadNumber = false;
        for(int i =0;i<arr.length;i++)
        {
            if(n % sum == 0)
            {
                isHarshadNumber = true;
            }
        }
        return isHarshadNumber;
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int n = scan.nextInt();
        int count = countDigit(n);
        int[] arr = new int[count];
        for(int i = 0;i<arr.length;i++)
        {
            arr[i] = n % 10;
            n = n / 10;
        }
        // find the count of digits
        System.out.println("count of digits in number :"+countDigit(n));
        // find sum of digits from an array
        System.out.println("sum of the square of digits of number : "+sumOfSquareOfDigits(arr));
        // find the harshad number or not
        if(checkHarshadNumber(arr,n))
        {
            System.out.println("Given number is Harshad number");
        }else {
            System.out.println("Given number is NOT an Harshad number");
        }
    }
}
