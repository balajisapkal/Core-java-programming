package com.bridgelabz.levelonejavacontrolflow;

import java.util.Scanner;

public class CheckNumberIsPositiveOrNegative {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int inputNumber = scan.nextInt();
        // check number
        if(inputNumber > 0)
        {
            System.out.println("POSITIVE");
        } else if (inputNumber < 0) {
            System.out.println("NEGATIVE");
        }else {
            System.out.println("ZERO");
        }
    }

}
