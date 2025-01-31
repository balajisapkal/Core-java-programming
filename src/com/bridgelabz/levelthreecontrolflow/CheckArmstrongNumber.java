package com.bridgelabz.levelthreecontrolflow;

public class CheckArmstrongNumber {
    public static void main(String[] args) {
        int inputNumber =153;
        int temp = inputNumber;
        int digit;
        int sum = 0;
        // loop for find the digit of number and adding to variable
        while(inputNumber > 0)
        {
            digit = inputNumber % 10;
            sum = sum + digit*digit*digit;
            inputNumber = inputNumber / 10;
        }
        if(sum == temp)
        {
            System.out.println("Given Number is Armstrong Number ");
        }else{
            System.out.println("Given Number is NOT Armstrong NUmber ");
        }
    }
}
