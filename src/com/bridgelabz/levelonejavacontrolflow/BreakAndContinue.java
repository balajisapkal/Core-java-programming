package com.bridgelabz.levelonejavacontrolflow;

public class BreakAndContinue {
    public static void main(String[] args) {
        int i=1;
        while(i<=10)
        {
//            if(i % 2 == 0)
//            {
//                continue;
//            }
            if(i == 7)
            {
                break;
            }
            System.out.println(i);
            i++;
        }
    }
}
