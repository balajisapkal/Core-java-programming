package com.bridgelabz.levelonejavastring;

import java.util.Scanner;

public class GenerateNumberFormatException {
    public static void generateException(String str)
    {
        int num = Integer.parseInt(str);
        System.out.println(num);
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a string : ");
        String str = scan.next();
        try{
            generateException(str);
        }catch (NumberFormatException e)
        {
            System.out.println("Numberformatexception is handle");
        }
    }
}
