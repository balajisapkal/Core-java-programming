//Write a program SpringSeason that takes two int values month and day from the command line and prints “Its a Spring Season” otherwise prints “Not a Spring Season”.
//        Hint =>
//        Spring Season is from March 20 to June 20


package com.bridgelabz.levelonejavacontrolflow;

import java.util.Scanner;

public class SpringSession {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a Month : ");
        int month = scan.nextInt();
        System.out.println("Enter the day : ");
        int day = scan.nextInt();
        // spring session
        boolean isSpring = (month == 3 && day >=20 && day <= 31) ||
                (month == 4 && day >= 1 && day <=30) ||
                (month == 5 && day >= 1 && day <=31) ||
                (month == 6 && day >= 1 && day <=20);
        if(isSpring)
        {
            System.out.println("It's a spring session");
        }else{
            System.out.println("It's a NOT a spring session");
        }
    }
}
