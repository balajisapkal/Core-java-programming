package com.bridgelabz.levelonejavaelement;

import java.util.Scanner;

public class CalculatePrice {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a price for single Item : ");
        int priceOfUnitItem = scan.nextInt();
        System.out.println("Enter Quantity of an single item : ");
        int numberOfItems = scan.nextInt();
        int totalPrice = priceOfUnitItem*numberOfItems;
        System.out.println("Total price of "+numberOfItems+" items is : "+totalPrice);
    }
}
