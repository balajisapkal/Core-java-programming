package com.bridgelabz.levelonejavamethods;

import java.util.Scanner;

public class FindQuotientAndReminder {
    public static int[] Quotient(int firstNumber, int secondNumber)
    {
        int quotient = firstNumber / secondNumber;
        int reminder = firstNumber % secondNumber;
        return new int[]{quotient,reminder};
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a first Number : ");
        int firstNumber = scan.nextInt();
        System.out.println("Enter a second Number : ");
        int secondNumber = scan.nextInt();
        int[] result = Quotient(firstNumber, secondNumber);
        System.out.println("Quotient of two number : "+result[0]+" and reminder is : "+result[1]);
    }
}
