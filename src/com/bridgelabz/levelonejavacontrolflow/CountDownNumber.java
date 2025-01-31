package com.bridgelabz.levelonejavacontrolflow;

import java.util.Scanner;

public class CountDownNumber {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a staring value : ");
        int inputNumber = scan.nextInt();
        while(inputNumber>=1)
        {
            System.out.println(inputNumber);
            inputNumber--;
        }
    }
}
