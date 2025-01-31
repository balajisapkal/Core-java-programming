package com.bridgelabz.levelonejavamethods;

import java.util.Scanner;

public class AtleteRunTrangularPark {
    public int calculatePremeter(int side1,int side2,int side3)
    {
        return side1+side2+side3;
    }
    public double calculateRound(int premeter)
    {
        int atleteNeedToRun = 5000; // 5km
        double rounds = (double) atleteNeedToRun / premeter;
        if(atleteNeedToRun % premeter == 0)
        {
            rounds = rounds + 1;
        }
        return rounds;
    }


    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a first side : ");
        int side1 = scan.nextInt();
        System.out.println("Enter a second side : ");
        int side2 = scan.nextInt();
        System.out.println("Enter a third side : ");
        int side3 = scan.nextInt();
        AtleteRunTrangularPark tp = new AtleteRunTrangularPark();
        int premeter = tp.calculatePremeter(side1,side2,side3);
        double round = tp.calculateRound(premeter);
        System.out.println("Athlete need to complete "+round+" rounds");
    }
}
