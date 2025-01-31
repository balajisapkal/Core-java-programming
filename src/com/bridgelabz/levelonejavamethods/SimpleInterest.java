package com.bridgelabz.levelonejavamethods;

import java.util.Scanner;

public class SimpleInterest {
    public double Interest(int principal, double rate, int time)
    {
        double simpleInterest = (principal*rate*time) / 100;
        return  simpleInterest;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a Principle : ");
        int principal = scan.nextInt();
        System.out.println("Enter a Rate : ");
        double rate = scan.nextDouble();
        System.out.println("Enter a Time : ");
        int time = scan.nextInt();
        SimpleInterest si = new SimpleInterest();
        System.out.println("Simple Interest of the amount is :"+si.Interest(principal,rate,time));
    }
}
