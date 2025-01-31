//Write a Program to compute the volume of Earth in km^3 and miles^3
//Hint => Volume of a Sphere is (4/3) * pi * r^3 and radius of earth is 6378 km
//O/P => The volume of earth in cubic kilometers is ____ and cubic miles is ____

package com.bridgelabz.levelonejavaelement;

public class CalculateVolumeOfEarth {
    public static void main(String[] args) {
        // create a variable for earth radius
        double radiusOfEarth = 6378;
        // formula for find the volume sphere
        double volumeOfEarth = ((double) 4 /3)*Math.PI*radiusOfEarth*3;
        System.out.println("The Volume of earth in cubic kilometers is "+volumeOfEarth);
    }
}
