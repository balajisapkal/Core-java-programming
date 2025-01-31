package com.bridgelabz.leveltwojavaelement;

public class SwappingOfTwoNumber {
    public static void main(String[] args) {
        int firstNumber = 10;
        int secondNumber = 20;
        int temp;
        //swapping two number using third variable
        temp = firstNumber;
        firstNumber = secondNumber;
        secondNumber  = temp;
        System.out.println("swap two number are : "+firstNumber+" "+secondNumber);
    }
}
