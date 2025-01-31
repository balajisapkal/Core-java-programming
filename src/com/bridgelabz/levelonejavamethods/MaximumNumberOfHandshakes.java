package com.bridgelabz.levelonejavamethods;

import java.util.Scanner;

public class MaximumNumberOfHandshakes {
    public double Handshakes(int numberOfStudent)
    {
        double maximumNuberHandshakes = (numberOfStudent*(numberOfStudent-1))/2;
        return  maximumNuberHandshakes;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int numberOfStudent = scan.nextInt();
        MaximumNumberOfHandshakes hs = new MaximumNumberOfHandshakes();
        double handshake = hs.Handshakes(numberOfStudent);
        System.out.println("Hand shakes : "+handshake);
    }
}
