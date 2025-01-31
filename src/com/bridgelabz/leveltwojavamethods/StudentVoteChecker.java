package com.bridgelabz.leveltwojavamethods;

import java.util.Scanner;

public class StudentVoteChecker {
    public static boolean chekVote(int age)
    {
        boolean isValid = true;
        if(age >= 18)
        {
            isValid = true;
        }else {
            isValid = false;
        }
        return isValid;
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a how many student : ");
        int noOfStudent = scan.nextInt();
        System.out.println("Enter a age of each student : ");
        int[] arr = new int[noOfStudent];
        for(int i=0;i<arr.length;i++)
        {
            arr[i] = scan.nextInt();
        }
        for(int i = 0;i < arr.length;i++)
        {
          if(chekVote(arr[i]))
          {
              System.out.println(arr[i]+" is student is applicable for voting");
          }else{
              System.out.println(arr[i]+" is student is NOT applicable for voting7");
          }
        }
    }
}
