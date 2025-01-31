//Sam’s mark in Maths is 94, Physics is 95 and Chemistry is 96 out of 100. Find the average percent mark in PCM
//I/P => NONE
//O/P => Sam’s average mark in PCM is ___


package com.bridgelabz.levelonejavaelement;

public class AverageMarkOfPcmGroup {
    public static void main(String[] args) {
        // create a variable for given subject
        int mathMark = 94;
        int physicsMark = 95;
        int chemistryMark = 96;
        // formula for find Average
        double averageMarks = (mathMark+physicsMark+chemistryMark)/3.0;
        System.out.println("Average of three subject is : "+averageMarks);
    }
}
