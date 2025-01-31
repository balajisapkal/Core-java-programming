package com.bridgelabz.leveltwojavacontrolflow;

import java.util.Scanner;

public class CheckPrimeNumber {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a Number :");
        int inputNumber = scan.nextInt();
        boolean isPrime = true;
        if(inputNumber <= 1)
        {
            isPrime = false;
        }
        for(int i=2;i<inputNumber;i++)
        {
            if(inputNumber % i == 0)
            {
                isPrime = false;
                break;
            }
        }
        if(isPrime)
        {
            System.out.println("Given Number is Prime Number ");
        }else{
            System.out.println("Given Number is NOT Prime Number");
        }
    }

}
