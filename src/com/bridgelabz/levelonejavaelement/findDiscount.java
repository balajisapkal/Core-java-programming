//The University is charging the student a fee of INR 125000 for the course. The University is willing to offer a discount of 10%. Write a program to find the discounted amount and discounted price the student will pay for the course.
//Hint =>
//Create a variable named fee and assign 125000 to it.
//Create another variable discountPercent and assign 10 to it.
//Compute discount and assign it to the discount variable.
//Compute and print the fee you have to pay by subtracting the discount from the fee.


package com.bridgelabz.levelonejavaelement;

public class findDiscount {
    public static void main(String[] args) {
        int stuFee = 125000;
        int discount = 10;
        double discountNumber = (double) stuFee*discount/100;
        double studentNeedPayFee = stuFee - discountNumber;
        System.out.println("Student need to pay fee after "+discount+"% discount "+" is : "+studentNeedPayFee);
    }
}
