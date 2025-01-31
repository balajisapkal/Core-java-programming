package com.bridgelabz.leveltwojavaString;

import java.util.Random;
import java.util.Scanner;

public class StudentVotingEligibility {
    public static int[] generateRandomAges(int n)
    {
        Random ran = new Random();
        int[] arr = new int[n];
        for(int i =0;i<arr.length;i++)
        {
            arr[i] = ran.nextInt();
        }
        return arr;
    }
    public static String[][] checkVotingEligibillity(int[] arr)
    {
        String[][] result = new String[arr.length][2];
        for(int i =0;i<result.length;i++)
        {
            result[i][0] = String.valueOf(i);
            if(arr[i] < 0)
            {
                result[i][1] = "Invalid Age";
            }else if(arr[i] >= 18)
            {
                result[i][1] = "can vote";
            }else{
                result[i][1] = "can not vote";
            }
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int n = scan.nextInt();
        int[] arr = generateRandomAges(n);
        String[][] twoDArray = checkVotingEligibillity(arr);
        for(int i =0;i<twoDArray.length;i++)
        {
            for(int j =0;j<2;j++)
            {
                System.out.print(twoDArray[i][j]);
            }
            System.out.println();
        }
    }
}
