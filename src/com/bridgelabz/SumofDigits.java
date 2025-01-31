package com.bridgelabz;

import java.util.Scanner;

public class SumofDigits {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int no = scan.nextInt();
        int sum = 0;
        int r;
        while(no > 0)
        {
            r = no % 10;
            sum = sum +r;
            no = no /10;
        }
        System.out.println("sum of digit of given number : "+sum);
    }
}
