package com.bridgelabz.leveltwojavacontrolflow;

import java.util.Scanner;

public class LeapYear {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a year : ");
        int year = scan.nextInt();
        boolean isLeap = false;
        //beacause leap year concept start from an 1582
        if(year < 1582)
        {
            System.out.println("Invalid year");
        }
        if(year % 4 == 0)
        {
            isLeap = true;
            if(year % 100 == 0)
            {
                isLeap = false;
                if(year % 400 == 0)
                {
                    isLeap = true;
                }else {
                    isLeap = false;
                }
            }else {
                isLeap = true;
            }
        }else{
            isLeap = false;
        }
        if(isLeap)
        {
            System.out.println("Given year is Leap year");
        }else{
            System.out.println("given year is NOT Leap year");
        }
    }
}
