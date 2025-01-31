package com.bridgelabz.leveltwojavamethods;

import java.util.Scanner;

public class CheckLeapYear {
    public static boolean LeapYearCheck(int year)
    {
        boolean isLeap = true;
        if(year <= 1582)
        {
            System.out.println("The LeapYear program only works after 1582");
        }
        if(year % 4 == 0 || year % 100 !=0 || year % 400 == 0)
        {
            isLeap = true;
        }else {
            isLeap = false;
        }
        return isLeap;
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a year : ");
        int year = scan.nextInt();
        boolean isLeap = LeapYearCheck(year);
        if(isLeap)
        {
            System.out.println(year+" is a Leap year");
        }else {
            System.out.println(year+" is NOT a leap year");
        }
    }
}
