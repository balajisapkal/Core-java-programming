package com.bridgelabz.leveltwojavaelement;

import java.util.Scanner;

public class DoubleOperation {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a three numbers : ");
        double a = scan.nextInt();
        double b = scan.nextInt();
        double c = scan.nextInt();
        // perform the given operations
        double x = a+b*c;
        double y = a*b+c;
        double z = c+a/b;
        double w = a%b+c;
        System.out.println("Result of given operation are : "+x+" ,"+y+" ,"+z+" ."+w);
    }
}
