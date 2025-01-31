package com.bridgelabz.leveltwojavamethods;

import java.util.Scanner;

public class SumOfNaturalNumbers {
    public static int sumUsingRecursive(int inputNumber)
    {
        if(inputNumber == 1)
        {
          return 1;
        }
        return inputNumber + sumUsingRecursive(inputNumber-1);
    }
    public static int sumUsingLoop(int n){
        int sum =0;
        for(int i = 0;i<=n;i++)
        {
            sum = sum + i;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a Number : ");
        int inputNumber = scan.nextInt();
        int sumUsingRecersive = sumUsingRecursive(inputNumber);
        int sumUsingLoop = sumUsingLoop(inputNumber);

        if(sumUsingLoop == sumUsingRecersive)
        {
            System.out.println("Both result are same");
            System.out.println(sumUsingRecersive);
        }else {
            System.out.println("Both the result are NOT a same");
        }
    }
}
