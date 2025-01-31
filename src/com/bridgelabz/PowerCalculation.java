package com.bridgelabz;

import java.util.Scanner;

public class PowerCalculation {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a base : ");
        int base = scan.nextInt();
        int exponent = scan.nextInt();
        double result=1;
        // Without loop
//        double result = Math.pow(base,exponent);
//        System.out.println("the result of base "+base+" raised to power "+exponent+" is "+result);

        // Using loop
        for(int i=0;i < exponent;i++)
        {
            result = result * base;
        }
        System.out.println("Result of base "+base+" to the power "+exponent+" is "+result);
    }
}
