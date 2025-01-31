package com.bridgelabz.levelonejavaarray;

import java.util.Scanner;

public class CopyTwoDimentionalArrayToSingleDimentionalArray {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a element : ");
        int[][] inputArray = new int[3][3];
        for(int i = 0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
                inputArray[i][j] = scan.nextInt();
            }
        }
        System.out.println("Printing an array : ");
        int sumOfArray =0;
        for(int i= 0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
                System.out.print(inputArray[i][j]+" ");
                sumOfArray = sumOfArray + inputArray[i][j];
            }
            System.out.println();
        }
        System.out.println("Sum of the array is : "+sumOfArray);
    }
}
