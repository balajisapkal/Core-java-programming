package com.bridgelabz.levelonejavaarray;

import java.util.Scanner;

public class CheckStudentCanVote {
    public static void main(String[] args) {
        // take input from user
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the how many student : ");
        int numberOfStudent = scan.nextInt();
        int[] arr = new int[numberOfStudent];
        System.out.println("Enter a Age of each student :");
        for (int i = 0; i < numberOfStudent; i++) {
            arr[i] = scan.nextInt();
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 18) {
                System.out.println(arr[i] + " ");
            }
        }
        System.out.println("All above student is available for voting....");
    }
}
