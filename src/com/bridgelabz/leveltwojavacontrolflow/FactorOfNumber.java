package com.bridgelabz.leveltwojavacontrolflow;

import java.util.Scanner;

public class FactorOfNumber {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int inputNumber = scan.nextInt();
        System.out.println("Factor of the number are :");
        for(int i=1;i<inputNumber;i++)
        {
            if(inputNumber % i == 0)
            {
                System.out.println(i);
            }
        }

    }
}
