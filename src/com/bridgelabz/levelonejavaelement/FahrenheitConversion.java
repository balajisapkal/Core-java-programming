package com.bridgelabz.levelonejavaelement;

import java.util.Scanner;

public class FahrenheitConversion {
    public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
        System.out.println("Enter a temperture in c : ");
        int temp = scan.nextInt();
        double fahrenheit = (temp * 9/5)+32;
        System.out.println("temperture in fahrenheit : "+fahrenheit);
    }
}
