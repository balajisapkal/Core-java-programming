package com.bridgelabz.levelonejavaelement;

public class AreaOfTriangle {
    public static void main(String[] args) {
        // create a variable for base and height
        int base = 10;
        int height = 5;
        //calculate area of triangle in cm
        double area = 1/2.0*(double)base*height;
        // area in inches
        double areaInInches = area / 2.54;
        // area in feet
        double areaInFeet = areaInInches / 12;
        System.out.println("Area of triangle in cm : "+area+" and Area in inches : "
                +areaInInches+" and Area in feet : "+areaInFeet);

    }
}
