package com.bridgelabz.levelonejavacontrolflow;

import java.util.Scanner;

public class FindFictorialOfNumber {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int inputNumber = scan.nextInt();
        int fact = 1;
        for(int i =1;i<=inputNumber;i++)
        {
            fact = fact * i;
        }
        System.out.println("factorial of number : "+fact);
    }
}
