package com.bridgelabz.levelonejavamethods;

import java.util.Scanner;

public class SmallestAndLargest {
    public static int[] findLargest(int a, int b,int c)
    {
        int smallest = a;
        int largest = a;
        if(b < smallest)
        {
            smallest = b;
        }
        if(c < smallest)
        {
            smallest = c;
        }
        if(b > largest)
        {
            largest = b;
        }
        if(c > largest)
        {
            largest = c;
        }
        return new int[]{smallest,largest};
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a first Number : ");
        int firstNumber = scan.nextInt();
        System.out.println("Enter a second Number : ");
        int secondNumber = scan.nextInt();
        System.out.println("Enter a third number : ");
        int thirdNumber = scan.nextInt();
        int[] result = findLargest(firstNumber,secondNumber,thirdNumber);
        System.out.println("smallest number from three is "+result[0]+" and largest number : "+result[1]);
    }
}
