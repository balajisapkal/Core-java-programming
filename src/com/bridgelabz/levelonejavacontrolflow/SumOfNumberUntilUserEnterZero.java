package com.bridgelabz.levelonejavacontrolflow;

import java.util.Scanner;

public class SumOfNumberUntilUserEnterZero {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        double inputNumber = scan.nextInt();
        double sumOfNumbers = 0.0;
        // it's stop when user put 0
        while(inputNumber != 0)
        {
            sumOfNumbers = sumOfNumbers + inputNumber;
            System.out.println("Enter a number : ");
            inputNumber = scan.nextInt();
        }
        System.out.println("Total of the numbers : "+sumOfNumbers);
    }
}
