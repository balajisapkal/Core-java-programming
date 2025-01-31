package com.bridgelabz.leveltwojavaelement;

import java.util.Scanner;

public class WeightConverterPoundToKg {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Taking user input
        System.out.print("Enter weight in pounds: ");
        double weightInPounds = scanner.nextDouble();

        // Conversion formula
        double weightInKg = weightInPounds / 2.2;

        // Displaying the result
        System.out.println("The weight of the person in pounds is "+weightInPounds+" and in kg :"+ weightInKg);
    }
}
