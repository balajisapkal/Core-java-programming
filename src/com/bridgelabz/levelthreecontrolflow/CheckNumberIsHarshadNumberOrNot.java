package com.bridgelabz.levelthreecontrolflow;

public class CheckNumberIsHarshadNumberOrNot {
    public static void main(String[] args) {
        // create a variable for number
        int inputNumber = 21;
        int r;
        int sumOfDigit =0;
        while(inputNumber != 0)
        {
            r = inputNumber % 10;
            sumOfDigit = sumOfDigit +r;
            inputNumber = inputNumber /10;
        }
        if(inputNumber % sumOfDigit == 0)
        {
            System.out.println("Given Number is Harshad Number");
        }else {
            System.out.println("given number is NOT a Harshad number");
        }
    }
}
