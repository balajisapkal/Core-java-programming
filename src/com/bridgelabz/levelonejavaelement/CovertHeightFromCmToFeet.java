    package com.bridgelabz.levelonejavaelement;

    import java.util.Scanner;

    public class CovertHeightFromCmToFeet {
        public static void main(String[] args) {
            Scanner scan = new Scanner(System.in);
            System.out.println("Enter Height in cm : ");
            double inputHeight = scan.nextDouble();
            double heightInInch = inputHeight / 2.54;
            double heightInFeet = heightInInch / 12;
            double remainingInch = heightInInch % 12;
            System.out.println("height in cm "+inputHeight+" and in feet "+heightInFeet+" and inches : "+remainingInch);

        }
    }
