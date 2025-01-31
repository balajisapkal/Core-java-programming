package com.bridgelabz.levelonejavamethods;

import java.util.Scanner;

public class SpringSeason {
    public boolean checkSpringSeason(int day, int month)
    {
        // spring session 20 march to 20 june
        if(day >= 20 && month == 3 && day <= 31)
        {
            return true;
        } else if (day >= 1 && month == 4 && day <= 30) {
            return true;
        } else if (day >= 1 && month == 5 && day <= 31) {
            return true;
        } else if (day >= 20 && month == 6 && day <= 30) {
            return  true;
        }else {
            return false;
        }
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a month : ");
        int month = scan.nextInt();
        System.out.println("Enter a days : ");
        int days = scan.nextInt();
        SpringSeason ss = new SpringSeason();
        boolean isSpringSession = ss.checkSpringSeason(days, month);
        if(isSpringSession)
        {
            System.out.println("Given date is in spring session");
        }else{
            System.out.println("Given date is in NOT a spring session");
        }
    }
}
