package com.bridgelabz.levelonejavaarray;

import java.util.Scanner;

public class MultiplicationTableOfNumber {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a number from 6 to 9 : ");
        int inputNumber = scan.nextInt();
        int[] NumArray = new int[4];
        for(int i =6;i<=9;i++)
        {
            NumArray[i-6] = inputNumber*i;
            System.out.println(inputNumber+"*"+i+"="+NumArray[i-6]);
        }
    }
}
