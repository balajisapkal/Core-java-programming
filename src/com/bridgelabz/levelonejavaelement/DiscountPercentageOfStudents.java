//Write a new program similar to the program # 6 but take user input for Student Fee and University Discount
//Hint =>
//Create a variable named fee and take user input for fee.
//Create another variable discountPercent and take user input.
//Compute the discount and assign it to the discount variable.
//Compute and print the fee you have to pay by subtracting the discount from the fee.
//I/P => fee, discountPrecent
//O/P => The discount amount is INR ___ and final discounted fee is INR ___

package com.bridgelabz.levelonejavaelement;

import java.util.Scanner;

public class DiscountPercentageOfStudents {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a total fee : ");
        double studentfFee = scan.nextInt();
        System.out.println("Enter a discount percentage : ");
        double discount = scan.nextInt();
        // calculate discount amount
        double discountAmount = studentfFee*discount/100;
        // calculate final discounted fee
        double studentNeedToPayFee = studentfFee - discountAmount;
        System.out.println("The discount Amount is "+discountAmount+" and final discounted fee is "+studentNeedToPayFee);
    }
}
