package com.bridgelabz.leveltwojavaelement;

import java.util.Scanner;

public class NumberOfRoundToCompleteTrangularPark {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a first side : ");
        int side1 = scan.nextInt();
        System.out.println("Enter a second side : ");
        int side2 = scan.nextInt();
        System.out.println("Enter a third side : ");
        int side3 = scan.nextInt();
        int perimeter = side1+side2+side3;
        int atleteNeedToRun = 5000; // 5km
        double rounds = (double) atleteNeedToRun / perimeter;
        if(atleteNeedToRun % perimeter == 0)
        {
            rounds = rounds + 1;
        }
        System.out.println("Athlete need to complete "+rounds+" rounds");
    }
}
