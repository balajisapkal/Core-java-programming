//Write a program the find the distance in yards and miles for the distance provided by user in feets
//Hint => 1 mile = 1760 yards and 1 yard is 3 feet
//I/P => distanceInFeet
//O/P => Your Height in cm is ___ while in feet is ___ and inches is ___


package com.bridgelabz.levelonejavaelement;

import java.util.Scanner;

public class ConvertDistanceInYards {
    public static void main(String[] args) {
        // take input from a user in feet
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter distance in feet : ");
        int distanceInFeet  = scan.nextInt();
        // distance convert into yard
        int distanceInYard = distanceInFeet / 3;
        // distance convert into miles
        int distanceInMiles = distanceInYard /1760;
        System.out.println("distance in feet "+distanceInFeet+" and in yard : "
                +distanceInYard+" and in miles : "+distanceInMiles);
    }
}
