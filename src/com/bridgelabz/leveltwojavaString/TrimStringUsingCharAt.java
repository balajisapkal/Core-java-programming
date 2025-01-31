package com.bridgelabz.leveltwojavaString;

import java.util.Scanner;

public class TrimStringUsingCharAt {
    public static int[] findStringIndex(String str)
    {
        int start = 0; int end = str.length()-1;
        if(start <= end && start ==' ')
        {
            start++;
        }
        if(end >= start && end == ' ')
        {
            end--;
        }
        return new int[]{start,end};
    }
    public static String trimString(String str, int start, int end)
    {
        String result ="";
        for(int i =start;i<=end;i++)
        {
            result = result + str.charAt(i);
        }
        return result;
    }
    public static boolean compareString(String str1, String str2)
    {
        boolean isSame = false;
        if(str1.length() == str2.length())
        {
            for(int i =0;i<str1.length();i++)
            {
                if(str1.charAt(i) == str2.charAt(i))
                {
                    isSame =true;
                }
            }
        }
        return isSame;
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a string : ");
        String str = scan.nextLine();
        int[] indexes = findStringIndex(str);
        for (int i =0;i<indexes.length;i++)
        {
            System.out.println(indexes[i]);
        }
        String newStr = trimString(str,indexes[0],indexes[1]);
        String strUsingBuilt = str.trim();
        System.out.println(newStr);
        if(newStr.equals(strUsingBuilt))
        {
            System.out.println("Both string are same");
        }else{
            System.out.println("Both string are NOT same");
        }
    }
}
