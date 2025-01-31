package com.bridgelabz.levelthreejavamethods;

import java.util.Arrays;
import java.util.Scanner;

public class NumberCheckerToPerformOperation {
    public static int countDigit(int count)
    {
        return count;
    }
    public static int[] storeDigits(int n, int count)
    {
        int[] arr = new int[count];
        for(int i =0;i<arr.length;i++)
        {
            arr[i] = n % 10;
            n = n / 10;
        }
        return arr;
    }
    public static boolean checkDuckNumberOrNot(int[] arr)
    {
        boolean isDuck = true;
        for(int i = 0;i <arr.length;i++)
        {
            if(arr[i] == 0)
            {
                isDuck = false;
                break;
            }
        }
      return isDuck;
    }
    public static boolean checkArmstrongNumber(int[] arr, int n)
    {
        int sum =0;
        for(int i =0;i<arr.length;i++)
        {
            int m = arr[i];
            sum = sum + m*m*m;
        }
        return sum == n;
    }
    public static void largestAndSecondLargest(int[] arr)
    {
        int max = arr[0];
        int s_max = 0;
        for(int i =0;i<arr.length;i++)
        {
            if(arr[i] > max)
            {
                s_max = max;
                max = arr[i];
            } else if (arr[i] > s_max && arr[i] != max ) {
                s_max = arr[i];
            }
        }
        System.out.println("largest number is "+max+" and second largest : "+s_max);
    } public static void smallestAndSecondSmallest(int[] arr)
    {
        int smallestNum = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;
        for(int i = 0;i<arr.length;i++)
        {
            if(arr[i] < smallestNum)
            {
                secondSmallest = smallestNum;
                smallestNum = arr[i];
            }else if (arr[i] < secondSmallest && arr[i] != smallestNum)
            {
                secondSmallest = arr[i];
            }
        }
        System.out.println("smallest number from an array is : "+smallestNum+" and second smallest number is : "+secondSmallest);
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a numbers : ");
        int inputUser = scan.nextInt();
        int temp = inputUser;
        int count =0;
        while (temp != 0)
        {
            temp = temp / 10;
            count++;
        }

        int c = countDigit(count);
        System.out.println("Count of digits in the number is : "+c);
        int[] arr = storeDigits(inputUser, count);
        System.out.println("digis present in the number is : "+ Arrays.toString(arr));
        boolean isDuck = checkDuckNumberOrNot(arr);
        if(isDuck)
        {
            System.out.println("Given number is Duck number");
        }else{
            System.out.println("Given number is NOT Duck numberx`");
        }
        // Armstrong number
        boolean isArmstrong = checkArmstrongNumber(arr, inputUser);
        if(isArmstrong)
        {
            System.out.println("Given number is Armstrong Number");
        }else{
            System.out.println("Given number is NOT Armstrong number");
        }
        //  largest and second largest
         largestAndSecondLargest(arr);

        // smallest and second smallest
        smallestAndSecondSmallest(arr);
    }
}
