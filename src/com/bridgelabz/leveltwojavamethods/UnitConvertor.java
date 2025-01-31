package com.bridgelabz.leveltwojavamethods;

public class UnitConvertor {
    public static double convertFarhenheitToCelsius(double farhenheit)
    {
        double farhenhietToCelsius = (farhenheit - 32) *5/9;
        return farhenhietToCelsius;
    }
    public static double convertCelsiusToFarhenhiet(double celcius)
    {
        double celsiusToFarhenhiet = (celcius*9/5)+32;
        return celsiusToFarhenhiet;
    }
    public  static double poundToKg(double pound)
    {
        double pound2Kg = 0.453592;
        return pound * pound2Kg;
    }
    public static double kgToPound(double kg)
    {
        double km2Pound = 2.20462;
        return kg * km2Pound;
    }
    public static double gallonsToLiters(double gallons)
    {
        double gallons2Liters = 3.78541;
        return gallons * gallons2Liters;
    }
    public static double litersToGallons(double liters)
    {
        double liters2Gallons = 0.264172;
        return liters * liters2Gallons;
    }
    public static void main(String[] args) {
           double farhenheit = 32;
           double celsius = 2;
           double pound = 10;
           double kg = 12;
           double gallons = 4;
           double liters = 10;
        System.out.println("convert farhenheit to celsius : "+convertFarhenheitToCelsius(farhenheit));
        System.out.println("convert celsius to farhenheit : "+convertCelsiusToFarhenhiet(celsius));
        System.out.println("convert pound to kg : "+poundToKg(pound));
        System.out.println("convert kg to pound : "+kgToPound(kg));
        System.out.println("convert gallons to liters : "+gallonsToLiters(gallons));
        System.out.println("convert liters to gallons : "+litersToGallons(liters));
    }
}
