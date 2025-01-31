package com.bridgelabz.leveltwojavacontrolflow;

import java.util.Scanner;

public class FindBMI {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a Weight in kg : ");
        double weight = scan.nextDouble();
        System.out.println("Enter a Height in cm : ");
        double height = scan.nextDouble();
        // convert height cm to meter
        double heightInMeter = height /100;
        // calculate BMI
        double bmi = weight / (heightInMeter*heightInMeter);  //km/m^2
        System.out.println("BMI : "+bmi);
        if(bmi <= 18.4)
        {
            System.out.println("Under Weight");
        } else if (bmi >= 18.5 && bmi <= 24.9) {
            System.out.println("Normal");
        } else if (bmi >= 25 && bmi <= 39.4) {
            System.out.println("OverWeight");
        }else {
            System.out.println("Obese");
        }
    }
}
