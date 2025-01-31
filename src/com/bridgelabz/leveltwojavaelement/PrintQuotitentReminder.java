//Write a program to take 2 numbers and print their quotient and reminder
//Hint => Use division operator (/) for quotient and moduli operator (%) for reminder
//I/P => number1, number2
//O/P => The Quotient is ___ and Reminder is ___ of two number ___ and ___


package com.bridgelabz.leveltwojavaelement;

public class PrintQuotitentReminder {
    public static void main(String[] args) {
       // create a variable
        int number1 = 10;
        int number2 = 5;
        //calculate quotient
        double q = (double)number1/number2;
        // calculate reminder
        double r = (double) number1%number2;
        System.out.println("The Quotient is "+q+" and Reminder is "+r+" of two Number "+number1+" and "+number2);
    }
}
