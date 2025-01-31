package com.bridgelabz.stringHandling;

import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class RemoveString {
    public static String removeDublicate(String str)
    {
        Set<Character> set = new HashSet<>();
        StringBuilder newStr = new StringBuilder();
        for(char ch : str.toCharArray())
        {
            if(set.add(ch)){
                newStr.append(ch);
            }
        }
       return newStr.toString();
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a string : ");
        String str = scan.next();
        String newStr = removeDublicate(str);
        System.out.println("original String : "+str+" and after the remove duplicate element : "+newStr);
    }
}
