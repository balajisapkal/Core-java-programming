package com.bridgelabz.leveltwojavaarray;

import java.util.Scanner;

public class DisplayArrayInReverseOrder {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int inputNumber = scan.nextInt();
        int temp = inputNumber;
        int count=0;
        while (temp != 0)
         {
            temp = temp / 10;
            count++;
        }
        int[] arr = new int[count];
        int index = 0;
        while( inputNumber != 0)
        {
            arr[index] = inputNumber % 10;
            inputNumber = inputNumber / 10;
            index++;
        }
        System.out.println("Reversed Array : ");
        for(int i = 0;i<arr.length;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }
}
