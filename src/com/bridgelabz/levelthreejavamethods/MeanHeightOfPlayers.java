package com.bridgelabz.levelthreejavamethods;

import java.util.Arrays;
import java.util.Scanner;

public class MeanHeightOfPlayers {
    public static int findSum(int[] arr)
    {
        int sum = 0;
        for(int ele : arr)
        {
            sum = sum + ele;
        }
        return sum;
    }
    public static double findMeanOfPlayers(int[] arr)
    {
        return (double) findSum(arr) / 11;
    }
    public static int findShortestHeightFromPlayers(int[] arr)
    {
        Arrays.sort(arr);
        return arr[0];
    }
    public static int findTallestHeightFromPlayers(int[] arr)
    {
        Arrays.sort(arr);
        return arr[arr.length-1];
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a height of player :");
        int[] arr = new int[11];
        for(int i =0;i<arr.length;i++)
        {
            arr[i] = scan.nextInt();
        }
        for(int i =0;i<arr.length;i++)
        {
            System.out.println(arr[i]);
        }
        //
        int sum = findSum(arr);
        System.out.println("Sum of all the height of players : "+sum);
        double mean = findMeanOfPlayers(arr);
        System.out.println("Mean Height of all the players : "+mean);
        int sortestHeight = findShortestHeightFromPlayers(arr);
        System.out.println("Sortest height from all heights from players : "+sortestHeight);
        int tallestHeight = findTallestHeightFromPlayers(arr);
        System.out.println("tallest height from all height from players : "+tallestHeight);
    }
}
