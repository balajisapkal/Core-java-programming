package com.bridgelabz.levelonejavaarray;

import java.util.Scanner;

public class StoreFactorOfNumberInArray {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int inputNumber = scan.nextInt();
        int[] arr = new int[inputNumber];
        int index =0;
        for(int i = 1;i< inputNumber;i++)
        {
            if(inputNumber % i == 0)
            {
                arr[index++] = i;
            }
        }
        for(int i = 0;i<inputNumber;i++)
        {
            System.out.print(arr[i]+",");
        }
    }

}
