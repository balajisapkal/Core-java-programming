//Write a program to create a basic calculator that can perform addition, subtraction, multiplication, and division. The program should ask for two numbers (floating point) and perform all the operations
//Hint =>
//Create a variable number1 and number 2 and take user inputs.
//Perform Arithmetic Operations of addition, subtraction, multiplication and division and assign the result to a variable and finally print the result


package com.bridgelabz.levelonejavaelement;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a two number : ");
        int firstNumber = scan.nextInt();
        int secondNumber = scan.nextInt();
        // Addition of two number
        int add = firstNumber+secondNumber;
        // substartion of two number
        int sub = firstNumber-secondNumber;
        //multiplication of two number
        int mul = firstNumber*secondNumber;
        //division of two number
        int div = firstNumber/secondNumber;
        //print
        System.out.println("Addition of two number "+firstNumber+" and "+secondNumber+" is : "+add+
                " and substraction : "+sub+" and Multiplication is : "+mul+" and division is : "+div);
    }
}
