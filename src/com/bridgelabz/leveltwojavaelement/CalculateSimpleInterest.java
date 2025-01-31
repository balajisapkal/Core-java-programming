package com.bridgelabz.leveltwojavaelement;

import java.util.Scanner;

public class CalculateSimpleInterest {
    public static void main(String args[])
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a principle, rate and time : ");
        int principle = scan.nextInt();
        double rate = scan.nextDouble();
        int time =scan.nextInt();
        double SI = (principle*rate*time)/100;
        System.out.println("Simple Interest : "+SI);
    }
}
