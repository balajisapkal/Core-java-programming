package com.bridgelabz.levelonejavamethods;

import java.util.Scanner;

public class CheckPositiveOrNegative {
    public static int checkNumbers(int inputNumber)
    {
        if(inputNumber > 0)
        {
            return 1;
        }else if(inputNumber < 0){
            return -1;
        }else {
            return 0;
        }
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int inputNumber = scan.nextInt();
        CheckPositiveOrNegative pn = new CheckPositiveOrNegative();
        int result = pn.checkNumbers(inputNumber);
        if(result == 1)
        {
            System.out.println("Given Number is positive number");
        } else if (result == -1) {
            System.out.println("Given Number is negative number");
        }else {
            System.out.println("Given Number is Zero");
        }
    }
}
