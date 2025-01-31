package com.bridgelabz.levelonejavacontrolflow;

import java.util.Scanner;

public class SumNaturalNumber {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a Natural Number : ");
        int inputNumber = scan.nextInt();
        if(inputNumber >= 0)
        {
            int sumOfNaturalNumber = inputNumber*(inputNumber+1)/2;
            System.out.println("sum of the Natural Number : "+sumOfNaturalNumber);
        }else{
            System.out.println("Given NUmber is NOT natural number");
        }
    }
}
