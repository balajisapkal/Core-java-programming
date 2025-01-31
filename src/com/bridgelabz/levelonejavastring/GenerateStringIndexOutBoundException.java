package com.bridgelabz.levelonejavastring;

import java.util.Scanner;

public class GenerateStringIndexOutBoundException {
    public static void genetrateException(String str) {

        System.out.println(str.charAt(str.length()));
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a string : ");
        String str = scan.next();
        try {
            genetrateException(str);
        } catch (Exception e) {
            System.out.println("String Index out bound exception is handle");
        }
    }
}
