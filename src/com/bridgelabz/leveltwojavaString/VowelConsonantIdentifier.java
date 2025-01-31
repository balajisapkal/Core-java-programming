package com.bridgelabz.leveltwojavaString;

import java.util.Scanner;

public class VowelConsonantIdentifier {
    public static String typeIdentifier(char ch)
    {
        if(ch >= 'A' && ch <= 'B')
        {
            ch = (char)( ch + 32);
        }
        if(ch == 'a' || ch == 'e' || ch =='i' || ch == 'o' || ch =='u')
        {
            return "Vowel";
        } else if (ch >= 'a' && ch <= 'z') {
            return "Consonate";
        }else{
            return "NOT an character";
        }
    }
    public static String[][] countVowelAndConsonate(String str)
    {
        int length = str.length();
        String[][] arr = new String[length][2];
        for(int i =0;i<arr.length;i++)
        {
            char ch = str.charAt(i);
            arr[i][0] = String.valueOf(ch);
            arr[i][1] = typeIdentifier(ch);
        }
        return arr;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a String : ");
        String str = scan.next();
        String[][] arr = countVowelAndConsonate(str);
        for(int i =0;i<arr.length;i++)
        {
            for(int j =0;j<2;j++)
            {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
