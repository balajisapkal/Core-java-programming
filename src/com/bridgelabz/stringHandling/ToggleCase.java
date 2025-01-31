package com.bridgelabz.stringHandling;

import java.util.Scanner;

public class ToggleCase {
    public static String convertInToggleCase(String str)
    {
        StringBuilder newStr = new StringBuilder();
        for(char ch : str.toCharArray())
        {
            if(Character.isLowerCase(ch)){
                newStr = newStr.append(Character.toUpperCase(ch));
            } else if (Character.isUpperCase(ch)) {
                newStr = newStr.append(Character.toLowerCase(ch));
            }else{
                newStr = newStr.append(ch);
            }
        }
        return newStr.toString();
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a string : ");
        String str = scan.nextLine();
        String newStr = convertInToggleCase(str);
        System.out.println("Converted String : "+newStr);
    }
}
