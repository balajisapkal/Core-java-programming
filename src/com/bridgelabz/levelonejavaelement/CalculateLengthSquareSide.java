package com.bridgelabz.levelonejavaelement;

import java.util.Scanner;

public class CalculateLengthSquareSide {
    public static void main(String[] args) {
        // take an input from a user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a perimeter of square : ");
        int perimeter = scan.nextInt();
        // formula : p = 4*side
        //find the side of square
        double sideOfSquare = (double) perimeter /4;
        System.out.println("Side of square : "+sideOfSquare);
    }
}
