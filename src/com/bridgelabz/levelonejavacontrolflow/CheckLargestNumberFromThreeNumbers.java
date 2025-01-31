package com.bridgelabz.levelonejavacontrolflow;

public class CheckLargestNumberFromThreeNumbers {
    public static void main(String[] args) {
        int firstNumber = 10;
        int secondNumber = 20;
        int thirdNumber = 30;
        // calcualte largest number
        boolean isFirstLargest = firstNumber > secondNumber && firstNumber > thirdNumber;
        boolean isSecondLargest = secondNumber > firstNumber && secondNumber > thirdNumber;
        boolean isThirdLargest = thirdNumber > firstNumber && thirdNumber > secondNumber;
        System.out.println("is first Number the largest : "+isFirstLargest);
        System.out.println("is second Number the largest : "+isSecondLargest);
        System.out.println("is third Number the largest : "+isThirdLargest);
    }
}
