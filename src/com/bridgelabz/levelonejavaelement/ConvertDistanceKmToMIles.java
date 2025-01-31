package com.bridgelabz.levelonejavaelement;

import java.util.Scanner;

public class ConvertDistanceKmToMIles {
    public static void main(String[] args) {
        // take input from a user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the distance in Kilometer : ");
        int distanceInKm = scan.nextInt();
        // formula for converting km to Miles
        double distanceInMiles = distanceInKm*0.621371;
        System.out.println("converted distance km to miles : "+distanceInMiles);
    }
}
