package com.bridgelabz.levelthreejavamethods;

import java.util.Arrays;
import java.util.Scanner;

public class NumberCheckerToPerformNumber {
    public static int countDigit(int inputNumber)
    {
        int count = 0;
        while (inputNumber != 0)
        {
            inputNumber = inputNumber /10;
            count++;
        }
        return count;
    }
    public static int[] storeDigits(int inputNumber, int count)
    {
        int[] arr = new int[count];
        for(int i =0;i<arr.length;i++)
        {
            arr[i] = inputNumber % 10;
            inputNumber = inputNumber / 10;
        }
        return arr;
    }
    public static int[] reverseArray(int[] arr)
    {
        int index=0;
        for(int i =arr.length-1;i>=0;i--)
        {
            arr[index] = arr[i];
            index++;
        }
    return arr;
    }
    public static boolean checkPalindrome(int inputNumber)
    {
        int temp = inputNumber;
        int r;
        int rev=0;
        while(temp > 0)
        {
            r = temp % 10;
            rev = (rev*10)+r;
            temp = temp / 10;
        }
        return rev == inputNumber;
    }
    public static boolean checkDuckNumber(int[] arr)
    {
        boolean isDuck = true;
        for(int i =0;i<arr.length;i++)
        {
            if(arr[i] == 0)
            {
                isDuck = false;
                break;
            }
        }
        return isDuck;
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int inputNumber = scan.nextInt();
        // to find count of digits
        int count = countDigit(inputNumber);
        System.out.println("Count of digits of an number is "+count);
        // to store dits in an array
        int[] arr = storeDigits(inputNumber,count);
        System.out.println("store digits in array : "+ Arrays.toString(arr));
        // reverse to digit array
        System.out.println("Reverse the given array : "+ Arrays.toString(reverseArray(arr)));
        // check palindrome or not
       boolean isPalindrome = checkPalindrome(inputNumber);
       if(isPalindrome)
       {
           System.out.println("Given number is palindrome number");
       }else{
           System.out.println("Given number is NOT palindrome number");
       }
       // check the given number is duck number
        boolean isDuck = checkDuckNumber(arr);
       if(isDuck)
       {
           System.out.println("Given number is duck number");
       }else{
           System.out.println("Given number is NOT duck number");
       }
    }
}
