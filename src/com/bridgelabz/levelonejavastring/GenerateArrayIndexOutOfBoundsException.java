package com.bridgelabz.levelonejavastring;

import java.util.Scanner;

public class GenerateArrayIndexOutOfBoundsException {
    public static void generateException(int[] arr)
    {
        for(int i =0;i<=arr.length;i++)
        {
            System.out.println(arr[arr.length]);
        }
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter a element : ");
        int[] arr = new int[10];
        for(int i =0;i<arr.length;i++)
        {
            arr[i] = scan.nextInt(i);
        }
        generateException(arr);
//        try{
//            generateException(arr);
//        }catch (Exception e)
//        {
//            System.out.println("ArrIndexOutBoundException handle....");
//        }
    }
}
