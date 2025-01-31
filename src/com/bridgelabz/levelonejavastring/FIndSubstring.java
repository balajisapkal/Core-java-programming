package com.bridgelabz.levelonejavastring;

import java.util.Scanner;

public class FIndSubstring {
    public static String findSubstring(String str, int startIndex, int endIndex)
    {
        String newStr="";
       for(int i = startIndex;i<endIndex;i++)
       {
           newStr = newStr + str.charAt(i);
       }
     return newStr;
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a String : ");
        String str = scan.next();
        System.out.println("Enter a start and end index : ");
        int start = scan.nextInt();
        int end = scan.nextInt();
        String subStringUsingChartAt = findSubstring(str,start,end);
        String subStringUsingMethod = str.substring(start,end);
        System.out.println("sub-string using charAt : "+subStringUsingChartAt);
        System.out.println("sub-string using method : "+subStringUsingMethod);

    }
}
