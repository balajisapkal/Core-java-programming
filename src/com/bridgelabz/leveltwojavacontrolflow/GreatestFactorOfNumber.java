package com.bridgelabz.leveltwojavacontrolflow;

import java.util.Scanner;

public class GreatestFactorOfNumber {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a Number :");
        int inputNumber = scan.nextInt();
        int greatestFactor = 1;
        for(int i =inputNumber-1;i >=0;i--)
        {
            if(inputNumber % i == 0)
            {
                greatestFactor = i;
                break;
            }
        }
        System.out.println("Greatest factor of number "+inputNumber+" is : "+greatestFactor);
    }
}
