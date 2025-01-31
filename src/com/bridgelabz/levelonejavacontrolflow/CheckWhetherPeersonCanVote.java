package com.bridgelabz.levelonejavacontrolflow;

import java.util.Scanner;

public class CheckWhetherPeersonCanVote {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a age of the person : ");
        int ageOfPerson = scan.nextInt();
        if(ageOfPerson >=18)
        {
            System.out.println("The person can vote");
        }else {
            System.out.println("The person cannot vote");
        }
    }
}
