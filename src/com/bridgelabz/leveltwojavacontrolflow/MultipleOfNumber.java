package com.bridgelabz.leveltwojavacontrolflow;

public class MultipleOfNumber {
    public static void main(String[] args) {
        //create a variable for number
        int inputNumber =4;
        System.out.println("Multiple of given number are : ");
        for(int i =100;i>=1;i--)
        {
            if(i % inputNumber == 0)
            {
                System.out.println(i);
            }
        }
    }
}
