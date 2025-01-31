package com.bridgelabz.leveltwojavamethods;

public class VariousUnitConvertor {
    public static double convertKmToMiles(double distanceInKm)
    {
        double km2miles = 0.621371;
        double distanceKmToMiles = distanceInKm * km2miles;
        return distanceKmToMiles;
    }
    public static double convertMilesToKm(double distanceInMiles)
    {
        double miles2Km = 1.60934;
        double distanceMileasToKm = distanceInMiles *miles2Km;
        return distanceMileasToKm;
    }
    public static double convertMeterToFeet(double distanceInMeter)
    {
        double meter2Feet = 3.28084;
        double distancMeterToFeet = distanceInMeter * meter2Feet;
        return distancMeterToFeet;
    }
    public static double convertFeetToMeter(double distanceInFeet)
    {
        double feet2meter = 0.3048;
        double distanceFeetToMeter = distanceInFeet * feet2meter;
        return distanceFeetToMeter;
    }
    public static void main(String[] args) {
        double distanceInKm = 0.5;
        double distanceInMiles = 2;
        double distanceInMeter = 6;
        double distanceInFeet = 2;
        double kmToMiles = convertKmToMiles(distanceInKm);
        double milesToKm = convertMilesToKm(distanceInMiles);
        double meterToFeet = convertMeterToFeet(distanceInMeter);
        double feetToMeter = convertFeetToMeter(distanceInFeet);
        System.out.println("convert km to miles : "+kmToMiles);
        System.out.println("convert miles to km : "+milesToKm);
        System.out.println("convert meter to feet : "+meterToFeet);
        System.out.println("convert feet to meter : "+feetToMeter);
    }
}
