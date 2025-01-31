package com.bridgelabz.levelonejavaarray;

import java.util.Scanner;

public class StoreMultipleValue {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a numbers :");
        int[] arr= new int[10];
        int index=0;
        int sum =0;
        while(true)
        {
            int n = scan.nextInt();
            if(n <= 0)
            {
                break;
            }
            if(index > 10)
            {
                System.out.println("Index Invalid....");
            }
            arr[index]=n;
            index++;
        }
        for(int i=0;i<arr.length;i++)
        {
            sum = sum + arr[i];
        }
        System.out.println("Sum of all numbers : "+sum);
    }
}
