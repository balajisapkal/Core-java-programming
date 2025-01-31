package com.bridgelabz.leveltwojavaString;

import java.util.Scanner;

public class VowelConsonantCounter {
    public static String checkCharacterType(char ch)
    {
        if(ch >= 'A' && ch <= 'Z')
        {
            ch = (char) (ch +32);
        }
        if(ch =='a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
        {
            return "Vowel";
        }else if(ch >= 'a' && ch <='z')
        {
            return "Consonant";
        }else {
            return "NOT a letter";
        }
    }
    public static int[] countVowelsAndConsonants(String str)
    {
        int vowel =0;
        int consonate =0;

        for(int i =0;i<str.length();i++)
        {
          char ch =str.charAt(i);
          String type = checkCharacterType(ch);
          if(type.equals("Vowel")){
              vowel++;
          }else if(type.equals("Consonant"))
          {
              consonate++;
          }
        }
        return new int[]{vowel,consonate};
    }
    public static void main(String args[])
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a string : ");
        String str = scan.next();
        int[] count = countVowelsAndConsonants(str);
        System.out.println("Number of vowel : "+count[0]);
        System.out.println("Number of consonant : "+count[1]);
    }
}
