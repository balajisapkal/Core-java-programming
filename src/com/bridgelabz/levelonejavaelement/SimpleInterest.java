package com.bridgelabz.levelonejavaelement;

import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a principal : ");
        int p = scan.nextInt();
        System.out.println("Enter a rate : ");
        int r = scan.nextInt();
        System.out.println("Enter a time : ");
        int t = scan.nextInt();
        double si = (double) (p * r * t) / 100;
        System.out.println("Simple interest is : "+si);
    }
}
