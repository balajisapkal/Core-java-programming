package com.bridgelabz.stringHandling;

import java.util.Scanner;

public class CheckPalindromeString {
    public static boolean checkPalindrome(String str)
    {
        String rev = "";
        for(int i =0;i<str.length();i++)
        {
            rev = rev + str.charAt(i);
        }
        return str.equals(rev);
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a string : ");
        String str = scan.next();
        boolean isPalindrome = checkPalindrome(str);
        if(isPalindrome)
        {
            System.out.println("Given string is palindrome number");
        }else {
            System.out.println("Given string is NOT palindrome number");
        }
    }
}
