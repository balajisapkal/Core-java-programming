package com.bridgelabz.levelonejavamethods;

import java.util.Scanner;

public class Trigonometricfunctions {
    public static double[] VariousTrigonometicFunctions(double angle)
    {
        // convert the angle degree to radians
        double radians = Math.toRadians(angle);
        // find trigonometric functions
        double sin = Math.sin(radians);
        double cos = Math.cos(radians);
        double tan = Math.tan(radians);
        return new double[]{sin,cos,tan};
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a angle : ");
        double angle = scan.nextDouble();
        double[] result = VariousTrigonometicFunctions(angle);
        System.out.println("Trigonmetric functions like tan = "+result[2]+" ,sin = "+result[0]+" and cos = "+result[1]);
    }
}
