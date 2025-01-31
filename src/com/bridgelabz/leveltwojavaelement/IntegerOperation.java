//Write an IntOperation program by taking a, b, and c as input values and print the following integer operations
// a + b *c, a * b + c, c + a / b, and a % b + c. Please also understand the precedence of the operators.
//        Hint =>
//        Create variables a, b, c of int data type.
//        Take user input for a, b, and c.
//        Compute 3 integer operations and assign result to a variable
//        Finally print the result and try to understand operator precedence.


package com.bridgelabz.leveltwojavaelement;

import java.util.Scanner;

public class IntegerOperation {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a three numbers : ");
        int a = scan.nextInt();
        int b = scan.nextInt();
        int c = scan.nextInt();
        // perform the given operations
        int x = a+b*c;
        int y = a*b+c;
        int z = c+a/b;
        int w = a%b+c;
        System.out.println("Result of given operation are : "+x+" ,"+y+" ,"+z+" ."+w);
    }
}
