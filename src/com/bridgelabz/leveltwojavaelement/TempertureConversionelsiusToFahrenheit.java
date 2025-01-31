package com.bridgelabz.leveltwojavaelement;

public class TempertureConversionelsiusToFahrenheit  {
    public static void main(String[] args) {
        // create a variable
        int tempInCelsius = 20;
        // convert celsius to F
        double f = (double) (tempInCelsius *9/5)+32;
        System.out.println("Convert celsius to fahrenheit is : "+f);
    }
}
