package com.bridgelabz.leveltwojavacontrolflow;

public class PowerOfNumber {
    public static void main(String[] args) {
        // create a variable
        int number = 5;
        int power = 2;
        int result = 1;
        for(int i=1;i<=power;i++)
        {
            result = result*number;
        }
        System.out.println("final result number "+number+" of power "+power+" is : "+result);
    }
}
