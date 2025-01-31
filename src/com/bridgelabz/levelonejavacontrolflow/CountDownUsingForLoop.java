package com.bridgelabz.levelonejavacontrolflow;

import java.util.Scanner;

public class CountDownUsingForLoop {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a start number : ");
        int inputNumber = scan.nextInt();
        for(int i = inputNumber;i>=1;i--)
        {
            System.out.println(i);
        }
    }
}
