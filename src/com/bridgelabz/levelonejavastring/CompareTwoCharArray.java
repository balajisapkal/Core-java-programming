package com.bridgelabz.levelonejavastring;

import java.util.Scanner;

public class CompareTwoCharArray {
    public static char[] fetchElement(String str)
    {
        char[] strArr = new char[str.length()];
        for(int i =0;i<str.length();i++)
        {
            strArr[i] = str.charAt(i);
        }
        return strArr;
    }
    public static boolean compareArray(char[] arr1, char[] arr2)
    {
        boolean isSame = false;
        if(arr1.length == arr2.length)
        {
            for (int i = 0;i<arr1.length;i++)
            {
                if(arr1[i] == arr2[i])
                {
                isSame = true;
                }
            }
        }
        return isSame;
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a string : ");
        String str = scan.next();
        // fetch element from an string without using toCHarArray
        char[] strArr = fetchElement(str);
        for(char ele : strArr)
        {
            System.out.println(ele);
        }
        //fetch element from an string using toCharArray
        char[] strArrUsingChar = str.toCharArray();
        //compare two array
        boolean result = compareArray(strArr,strArrUsingChar);
        if(result)
        {
            System.out.println("Both array are same ");
        }else{
            System.out.println("Both array is NOT same");
        }
    }
}
