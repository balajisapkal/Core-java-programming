package com.bridgelabz.levelonejavacontrolflow;

import java.util.Scanner;

public class CalculateOddAndEvenNumbers {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int inputNumber = scan.nextInt();
        System.out.println("Even nnumbers : ");
        for(int i =0;i<=inputNumber;i++)
        {
            if(i % 2 == 0) {
                System.out.println(i);
            }
        }
        System.out.println("Odd NUmber :");
        for(int i =0;i<=inputNumber;i++)
        {
            if(i % 2 != 0)
            {
                System.out.println(i);
            }
        }

    }
}
