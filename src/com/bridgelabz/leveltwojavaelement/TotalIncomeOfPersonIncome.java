//Create a program to find the total income of a person by taking salary and bonus from user
//        Hint =>
//        Create a variable named salary and take user input.
//        Create another variable bonus and take user input.
//        Compute income by adding salary and bonus and print the result


        package com.bridgelabz.leveltwojavaelement;

import java.util.Scanner;

public class TotalIncomeOfPersonIncome {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a salary and bonus : ");
        int salary = scan.nextInt();
        double bonus = scan.nextDouble();
        // calculate income
        double toatalIncome = salary + bonus;
        System.out.println("income of person : "+toatalIncome);
    }
}
