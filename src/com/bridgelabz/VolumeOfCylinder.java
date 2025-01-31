package com.bridgelabz;

import java.util.Scanner;

public class VolumeOfCylinder {
    public static double area(int r)
    {
        double area = 2*3.14*r*r;
        return area;
    }
    public static double volume(int r,int h)
    {
        double v = area(r)*h;
        return v;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a radius : ");
        double r = scan.nextInt();
        area(4);
        System.out.println("Volume of cylinder is : ");
    }
}
