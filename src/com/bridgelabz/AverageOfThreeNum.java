package com.bridgelabz;

import java.util.Scanner;

public class AverageOfThreeNum {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a three Numbers : ");
        int a = scan.nextInt();
        int b = scan.nextInt();
        int c = scan.nextInt();
        int sum = 0;
        sum = a+b+c;
        double average = sum/3;
        System.out.println("Average of three Number is : "+average);
    }
}
