package com.bridgelabz;

import java.util.Scanner;

public class PeremeterOfRectangle {
    public static void main(String args[])
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a length and width : ");
        int length = scan.nextInt();
        int width = scan.nextInt();
        double premeter = 2*(length+width);
        System.out.println("premeter of Rectangle : "+premeter);
    }

}
