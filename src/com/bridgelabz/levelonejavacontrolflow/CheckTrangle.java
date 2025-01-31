package com.bridgelabz.levelonejavacontrolflow;

import java.util.Scanner;

public class CheckTrangle {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a three angle : ");
        int a =scan.nextInt();
        int b =scan.nextInt();
        int c= scan.nextInt();
        if(a+b+c == 180)
        {
            System.out.println("Given angle are the internal angle of trangle");
        }else{
            System.out.println("given angle are NOT an internal angle of trangle");
        }
    }
}
