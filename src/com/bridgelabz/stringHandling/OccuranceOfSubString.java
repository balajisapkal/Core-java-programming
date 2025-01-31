package com.bridgelabz.stringHandling;

import java.util.Scanner;

public class OccuranceOfSubString {
    public static int countOFSubString(String str, String subStr)
    {
        int count =0;
        int index = 0;
        while((index = str.indexOf(subStr,index)) != -1)
        {
            count++;
            index = index +subStr.length();
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a String : ");
        String str = scan.nextLine();
        System.out.println("Enter a substring :");
        String subString = scan.next();
        int count = countOFSubString(str,subString);
        System.out.println("count of substring is : "+count);
    }
}
