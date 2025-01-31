package com.bridgelabz.leveltwojavaelement;

import java.util.Scanner;

public class DivideChcolatesInStudents {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a numbers of chcolates : ");
        int numberOfChcolates = scan.nextInt();
        System.out.println("Enter a numbers of students : ");
        int numberOfStudents = scan.nextInt();
        int eachStudentChcolates = numberOfChcolates / numberOfStudents;
        int remainingStudentChcolates = numberOfChcolates % numberOfStudents;
        System.out.println("Divided chcolates with students is :"+eachStudentChcolates+" and remaining chcolates : "+remainingStudentChcolates);

    }
}
