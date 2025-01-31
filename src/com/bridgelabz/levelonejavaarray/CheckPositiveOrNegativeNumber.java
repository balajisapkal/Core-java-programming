package com.bridgelabz.levelonejavaarray;

import java.util.Scanner;

public class CheckPositiveOrNegativeNumber {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a how many numbers :");
        int inputTotalNumber = scan.nextInt();
        System.out.println("Enter a numbers : ");
        int[] numberArray = new int[inputTotalNumber];
        for(int i = 0;i<numberArray.length;i++) {
            numberArray[i] = scan.nextInt();
        }
    for(int numIndex=0;numIndex<numberArray.length;numIndex++)
    {
        if(numIndex > 0)
        {
            if(numIndex % 2 == 0)
            {
                System.out.println(numIndex+" is Even Number");
            }else {
                System.out.println(numIndex+" is ODD number");
            }
        } else if (numIndex < 0) {
            System.out.println(numIndex+" is Negative number");
        }else {
            System.out.println(numIndex+" is equal to zero");
        }
    }
        if (numberArray[0] == numberArray[numberArray.length-1]) {
            System.out.println("Ya, First element and last element in the array is same");
        }else{
            System.out.println("both first and last element is different");
        }

    }
}
