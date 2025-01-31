// convert a temperature from Celsius to Fahrenheit

package com.bridgelabz.leveltwojavaelement;

import java.util.Scanner;

public class convertTemperture {
    public static void main(String arg[])
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter Tempeture in Celsius : ");
        double temp = scan.nextInt();
        double fahrenheit = (temp*9/5)+32;
        System.out.println("tempeture in fahrenheit : "+fahrenheit);
    }
}
