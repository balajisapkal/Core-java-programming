package com.bridgelabz.levelonejavaarray;

import java.util.Scanner;

public class FindMeanHeightOfPlayers {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a how many student playing football : ");
        int n = scan.nextInt();
        System.out.println("Enter a height of each student : ");
        double[] heightOfPlayers = new double[n];
        double meanHeight;
        double sumOfHeightOfStudent =0;
        for(int i = 0;i <heightOfPlayers.length;i++)
        {
            heightOfPlayers[i] = scan.nextDouble();
        }
        for(int i=0;i<heightOfPlayers.length;i++)
        {
            sumOfHeightOfStudent = sumOfHeightOfStudent + heightOfPlayers[i];
        }
        meanHeight = sumOfHeightOfStudent / heightOfPlayers.length;
        System.out.println("Mean Height of players : "+meanHeight);
    }
}
