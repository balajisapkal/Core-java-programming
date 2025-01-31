package com.bridgelabz.leveltwojavamethods;

public class differentUnitConvertor {
    public static double convertYardsToFeet(double yard)
    {
        double yards2feet = 3;
        return yard * yards2feet;
    }
    public static  double convertFeetToYard(double feet)
    {
        double feet2yard = 0.333333;
        return  feet * feet2yard;
    }
    public static double convertMeterToInches(double meter)
    {
        double meter2inches = 39.3701;
        return meter * meter2inches;
    }
    public static double convertInchesToCentieter(double inches)
    {
        double inches2cm = 2.54;
        return inches * inches2cm;
    }

    public static void main(String[] args) {
          double yard = 2;
          double feet = 6;
          double meter = 100;
          double inches = 24;
        System.out.println("convert yard to feet : "+convertYardsToFeet(yard));
        System.out.println("convert meter to inches : "+convertMeterToInches(meter));
        System.out.println("convert feet to yard : "+convertFeetToYard(feet));
        System.out.println("convert inches to centimeter : "+convertInchesToCentieter(inches));
    }
}
