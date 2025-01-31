package com.bridgelabz.levelonejavacontrolflow;

public class CheckNumberDivisbleByFive {
    public static void main(String[] args) {
        int inputNumber = 20;
        if(inputNumber % 5 == 0)
        {
            System.out.println(inputNumber+" is divisble by 5");
        }else{
            System.out.println("NOT divisble by 5");
        }
    }
}
