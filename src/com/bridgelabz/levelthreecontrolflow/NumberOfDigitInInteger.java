package com.bridgelabz.levelthreecontrolflow;

public class NumberOfDigitInInteger {
    public static void main(String[] args) {
        // create a variable for number
        int inputNumber = 12356;
        int r;
        int count =0;
        while(inputNumber != 0)
        {
            r = inputNumber % 10;
            count++;
            inputNumber = inputNumber / 10;
        }
        System.out.println("Number of digit in the given number is : "+count);
    }
}
