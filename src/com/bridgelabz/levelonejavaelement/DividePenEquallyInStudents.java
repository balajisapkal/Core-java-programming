package com.bridgelabz.levelonejavaelement;

public class DividePenEquallyInStudents {
    public static void main(String[] args) {
        // create variable
        int numberOfPen = 14;
        int numberOfStudent = 3;
        // formula
        int penPerStudent = numberOfPen / numberOfStudent;
        int remainingPen = numberOfPen % numberOfStudent;
        System.out.println("The Pen Per Student is "+penPerStudent+" and the remaining pen not distributed is "+remainingPen);
    }
}
