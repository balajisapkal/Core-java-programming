//Create a program to find the maximum number of handshakes among N number of students.
//        Hint =>
//Get integer input for numberOfStudents variable.
//Use the combination = (n * (n - 1)) / 2 formula to calculate the maximum number of possible handshakes.
//Display the number of possible handshakes.


package com.bridgelabz.levelonejavaelement;

public class Handshakes {
    public static void main(String[] args) {
        // create a variable
        int numberOfStudents  = 10;
        double maxNumberOfHandshake = (double) (numberOfStudents  * (numberOfStudents  - 1)) / 2;
        System.out.println("Maximum Number of Handshake is : "+maxNumberOfHandshake);
    }
}
