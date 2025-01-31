package com.bridgelabz.levelonejavamethods;

import java.util.Scanner;

public class SumOfNaturalNumbers {
    public static void NaturalNumbers(int n)
    {
        for(int i =1;i<=n;i++)
        {
            System.out.println(i);
        }

    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int inputNumber = scan.nextInt();
        System.out.println("Natural Numbers : ");
        NaturalNumbers(inputNumber);
    }
}
