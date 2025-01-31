package com.bridgelabz.stringHandling;

import java.util.Scanner;

public class LongestWord {
    public static String findLongest(String str)
    {
        String[] word = str.split("\\s+");
        String longeatWord = "";
        for(String ele : word)
        {
            if(ele.length() >longeatWord.length())
            {
                longeatWord = ele;
            }
        }
        return longeatWord;
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a string : ");
        String str = scan.nextLine();
        String longeatWord = findLongest(str);
        System.out.println("Longest word is : "+longeatWord);
    }
}
