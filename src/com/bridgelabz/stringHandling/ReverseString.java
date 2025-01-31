package com.bridgelabz.stringHandling;

import java.util.Scanner;

public class ReverseString {
    public static String reverseString(String str)
    {
        String reverseString = "";
        for(int i =str.length()-1;i>=0;i--)
        {
            reverseString = reverseString + str.charAt(i);
        }
        return reverseString;
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a string : ");
        String inputStr = scan.next();
        String rev = reverseString(inputStr);
        System.out.println("Reverse string is : "+rev);
    }
}
