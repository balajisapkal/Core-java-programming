package com.bridgelabz.levelthreejavamethods;

import java.util.Scanner;

public class NumberCheckerPerformOperations {
    public static boolean checkPrimeNumber(int inputNumber)
    {
        boolean isPrime = true;
        if(inputNumber == 0 && inputNumber == 1)
        {
            isPrime = false;
        }
        for(int i =2;i<inputNumber;i++)
        {
            if(inputNumber % i == 0)
            {
                isPrime = false;
            }
        }
        return isPrime;
    }
    public  static boolean checkNeonNumber(int inputNumber)
    {
        int square = inputNumber*inputNumber;
        int r;
        int sum=0;
        while (square > 0)
        {
            r = square % 10;
            sum = sum +r;
            square = square / 10;
        }
        return sum == inputNumber;
    }
    public static boolean checkSpyNumber(int inputNumber)
    {
        int sumOfDigit = 0;
        int productOfDigit = 1;
        int r;
        while (inputNumber > 0)
        {
            r = inputNumber % 10;
            sumOfDigit = sumOfDigit + r;
            productOfDigit = productOfDigit * r;
            inputNumber = inputNumber / 10;
        }
        return sumOfDigit == productOfDigit;
    }
    public static boolean checkAutomorphicNumber(int n)
    {
        int square = n * n;
        int lastDigit = square % 10;
        return n == lastDigit;
    }
    public static boolean checkBuzzNumber(int n)
    {
        int endDigit = n % 10;
        boolean isBuzz = false;
        if(n % 7 == 0 || endDigit == 7)
        {
            isBuzz = true;
        }
        return isBuzz;
    }
    public static void main(String args[])
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int inputNumber = scan.nextInt();
        // check given number is prime number or not
        boolean isPrime = checkPrimeNumber(inputNumber);
        if(isPrime)
        {
            System.out.println("Given number is prime number");
        }else{
            System.out.println("Given number is NOT prime number");
        }
        // check given number is neon number
        boolean isNeon = checkNeonNumber(inputNumber);
        if(isNeon)
        {
            System.out.println("Given number is neon number");
        }else{
            System.out.println("Given number is NOT neon number ");
        }
        // check number is spy number or NOT
        boolean isSpy = checkSpyNumber(inputNumber);
        if(isSpy)
        {
            System.out.println("Given number is spy number");
        }else{
            System.out.println("Given number is NOT spy number");
        }
        // check the given number is Automorphic number or NOT
        boolean isAutomorphic = checkAutomorphicNumber(inputNumber);
        if(isAutomorphic)
        {
            System.out.println("Given number is Automorphic number");
        }else{
            System.out.println("Given number is NOT Automorphic number");
        }
        // check given number is fuzz number or NOT
        boolean isFuzz = checkBuzzNumber(inputNumber);
        if(isFuzz)
        {
            System.out.println("Given number is fuzz number");
        }else{
            System.out.println("Given number is NOT fuzz number");
        }
    }
}
