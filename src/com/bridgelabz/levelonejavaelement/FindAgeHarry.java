//Write a program to find the age of Harry if the birth year is 2000. Assume the Current Year is 2024
//I/P => NONE
//O/P => Harry's age in 2024 is ___


package com.bridgelabz.levelonejavaelement;

public class FindAgeHarry  {
    public static void main(String[] args) {
        // create a variable birtYear and currentYear
        int birthYearOfHarry  = 2000;
        int currentYearOfHarry  = 2024;
        String personName = "Harry";
        int age = currentYearOfHarry - birthYearOfHarry;
        System.out.println("Age of "+personName+" is : "+age);
    }
}
