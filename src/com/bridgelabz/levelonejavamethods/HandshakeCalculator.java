package com.bridgelabz.levelonejavamethods;

import java.util.Scanner;

public class HandshakeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get input for number of students
        System.out.print("Enter the number of students: ");
        int numberOfStudents = scanner.nextInt();

        // Validate input
        if (numberOfStudents < 2) {
            System.out.println("At least 2 students are required for a handshake.");
        } else {
            // Calculate maximum handshakes using combination formula
            int maxHandshakes = (numberOfStudents * (numberOfStudents - 1)) / 2;
            System.out.println("Maximum number of handshakes: " + maxHandshakes);
        }

        scanner.close();
    }
}

