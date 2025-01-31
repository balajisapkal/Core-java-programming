package com.bridgelabz.levelonejavamethods;

import java.util.Scanner;

public class WindChillTemerture {
    public static double calculateWindCHill(double temperture, double windSpeed)
    {
        double windChill = 35.74 + 0.6215 * temperture + (0.4275*temperture - 35.75)*Math.pow(windSpeed,0.16);
        return  windChill;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a temperture : ");
        int temperture = scan.nextInt();
        System.out.println("Enter a wind speed : ");
        int windSpeed = scan.nextInt();
        System.out.println("Wind chill temperture is : "+calculateWindCHill(temperture,windSpeed));
    }
}
