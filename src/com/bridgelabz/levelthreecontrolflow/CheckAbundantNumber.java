//An abundant number is an integer in which the sum of all the divisors of the number is greater than the number
//        itself

package com.bridgelabz.levelthreecontrolflow;

public class CheckAbundantNumber {
    public static void main(String[] args) {
        int inputNumber =12;
        int sum =0;
        for(int i=1;i<inputNumber;i++)
        {
            if(inputNumber % i == 0)
            {
                sum =sum + i;
            }
        }
        // check sum is grater than number
        if(sum > inputNumber)
        {
            System.out.println("Given Number is Abundant Number");
        }else {
            System.out.println("Given Number is NOT a Abundant Number");
        }
    }
}
