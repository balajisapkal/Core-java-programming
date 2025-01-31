package com.bridgelabz.levelthreecontrolflow;

import java.util.Scanner;

public class CalculatorUsingSwitch {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a first number : ");
        int firstNumber = scan.nextInt();
        System.out.println("Enter a second number : ");
        int secondNumber = scan.nextInt();
        System.out.println("Enter a operator for Perform operations : ");
        String operator = scan.next();
        switch (operator)
        {
            case "+":
                System.out.println("Addtion of two Number : "+(firstNumber+secondNumber));
                break;
            case "-":
                System.out.println("Substration of two Number : "+(firstNumber-secondNumber));
                break;
            case "*":
                System.out.println("Multiplication of two number : "+(firstNumber*secondNumber));
                break;
            case "/":
                if(secondNumber != 0)
                {
                    System.out.println("Division of two numbers : "+(firstNumber / secondNumber));
                }else {
                    System.out.println("can not divisible by 0");
                }
                break;
            default:
                System.out.println("This NOT valid operator");
        }
    }
}
