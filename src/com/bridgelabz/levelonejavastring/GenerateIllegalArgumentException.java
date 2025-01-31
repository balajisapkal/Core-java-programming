package com.bridgelabz.levelonejavastring;

import java.util.Scanner;

public class GenerateIllegalArgumentException {
    public static void generateException(String str)
    {
        int startIndex = 4;
        int endIndex = 2;
        String newStr = str.substring(startIndex,endIndex);
        System.out.println(newStr);
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a string : ");
        String str = scan.next();
        generateException(str);
    }
}
