package com.bridgelabz.leveltwojavaarray;

import java.util.Scanner;

public class StudentGrades {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Taking input for the number of students
        int studentCount;
        do {
            System.out.print("Enter the number of students (must be > 0): ");
            studentCount = scanner.nextInt();
        } while (studentCount <= 0);

        // Define arrays to store student marks, percentages, and grades
        int[][] marks = new int[studentCount][3]; // [][0] = Physics, [][1] = Chemistry, [][2] = Maths
        double[] percentages = new double[studentCount];
        String[] grades = new String[studentCount];

        // Taking input for marks
        for (int i = 0; i < studentCount; i++) {
            System.out.println("\nEnter marks for Student " + (i + 1) + ":");

            for (int j = 0; j < 3; j++) {
                String subject = (j == 0) ? "Physics" : (j == 1) ? "Chemistry" : "Maths";

                do {
                    System.out.print(subject + " marks (out of 100): ");
                    marks[i][j] = scanner.nextInt();

                    if (marks[i][j] < 0 || marks[i][j] > 100) {
                        System.out.println("Invalid marks! Enter a number between 0 and 100.");
                    }
                } while (marks[i][j] < 0 || marks[i][j] > 100);
            }
        }

        // Calculate percentage and assign grade
        for (int i = 0; i < studentCount; i++) {
            int totalMarks = marks[i][0] + marks[i][1] + marks[i][2];
            percentages[i] = (totalMarks / 300.0) * 100;

            // Assign Grade
            if (percentages[i] >= 90) {
                grades[i] = "A+";
            } else if (percentages[i] >= 80) {
                grades[i] = "A";
            } else if (percentages[i] >= 70) {
                grades[i] = "B+";
            } else if (percentages[i] >= 60) {
                grades[i] = "B";
            } else if (percentages[i] >= 50) {
                grades[i] = "C";
            } else if (percentages[i] >= 40) {
                grades[i] = "D";
            } else {
                grades[i] = "Fail";
            }
        }

        // Display Results - Different Format (Grouped by Student)
        for (int i = 0; i < studentCount; i++) {
            System.out.println("\nStudent " + (i + 1) + " Details:");
            System.out.println("----------------------------");
            System.out.println("Physics Marks  : " + marks[i][0]);
            System.out.println("Chemistry Marks: " + marks[i][1]);
            System.out.println("Maths Marks    : " + marks[i][2]);
            System.out.println("Percentage     : " + String.format("%.2f", percentages[i]) + "%");
            System.out.println("Grade          : " + grades[i]);
            System.out.println("----------------------------");
        }

        scanner.close();
    }
}

