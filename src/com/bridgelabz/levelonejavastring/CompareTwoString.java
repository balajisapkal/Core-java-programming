package com.bridgelabz.levelonejavastring;

import java.util.Scanner;

public class CompareTwoString {
    public static boolean compareString(String str1, String str2)
    {
        boolean isSame = false;
        if(str1.length() == str2.length())
        {
        for(int i = 0;i<str1.length();i++)
        {
            if(str1.charAt(i) == str2.charAt(i))
            {
                isSame = true;
            }
        }
        }
        return isSame;
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a first string : ");
        String str1 = scan.next();
        System.out.println("Enter a second string : ");
        String str2 = scan.next();
        boolean comapreUsingEqual = str1.equals(str2);
        boolean compareUsingCharAt = compareString(str1,str2);
        System.out.println("compare string using equal : "+comapreUsingEqual);
        System.out.println("compare string using charAt : "+compareUsingCharAt);
        if(comapreUsingEqual == compareUsingCharAt)
        {
            System.out.println("output of both the method is same");
        }else{
            System.out.println("output of both the method are NOT same");
        }
    }
}
