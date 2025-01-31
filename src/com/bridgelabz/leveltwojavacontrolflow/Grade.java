package com.bridgelabz.leveltwojavacontrolflow;

import java.util.Scanner;

public class Grade {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a marks physcis : ");
        int physics = scan.nextInt();
        System.out.println("Enter a marks of chemistry : ");
        int chemistry = scan.nextInt();
        System.out.println("Enter a marks of maths : ");
        int math = scan.nextInt();
        // calculate total marks
        int total = physics+chemistry+chemistry;
        double percentage = ((double) total/300)*100;
        if(percentage >= 80)
        {
            System.out.println("A");
        } else if (percentage >= 70 && percentage <=79) {
            System.out.println("B");
        } else if (percentage >= 60 && percentage <=69) {
            System.out.println("C");
        } else if (percentage >= 50 && percentage <= 59) {
            System.out.println("D");
        } else if (percentage >= 40 && percentage <= 49) {
            System.out.println("E");
        }else{
            System.out.println("R");
        }
    }
}
