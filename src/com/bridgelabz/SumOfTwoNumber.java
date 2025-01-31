package com.bridgelabz;

import java.util.Scanner;

public class SumOfTwoNumber {
    public static void main(String args[])
    {
        Scanner scan =new Scanner(System.in);
        System.out.println("Enter a first Number : ");
        int a = scan.nextInt();
        int b = scan.nextInt();
        int c =a + b;
        System.out.println("Sum of two Numbers : "+c);
    }
}
