package com.bridgelabz.stringHandling;

import java.util.Scanner;

public class CountVowelsAndConsonants {
    public static int[] vowelAndConsonants(String str)
    {
        int vowelCount = 0;
        int consonateCount = 0;
        for(int i =0;i<str.length();i++)
        {
            if(str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i)=='i' ||str.charAt(i)=='o' || str.charAt(i)=='u')
            {
                vowelCount++;
            }else {
                consonateCount++;
            }
        }
        return new int[]{vowelCount,consonateCount};
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a string : ");
        String inputString = scan.next();
        int[] arr = vowelAndConsonants(inputString);
        System.out.println("vowel count : "+arr[0]+" and consonate count : "+arr[1]);
    }
}
