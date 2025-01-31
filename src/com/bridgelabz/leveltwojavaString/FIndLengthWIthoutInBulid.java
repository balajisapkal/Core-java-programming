package com.bridgelabz.leveltwojavaString;

import java.util.Scanner;

public class FIndLengthWIthoutInBulid {
    public static int findLength(String str)
    {
        int count = 0;
        try{
            while(true)
            {
                str.charAt(count);
                count++;
            }
        }catch (Exception e)
        {

        }
        return count;
    }
    public static void main(String args[])
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a string : ");
        String str = scan.next();
         int length = findLength(str);
        System.out.println("Length of string is : "+length);
    }

}
