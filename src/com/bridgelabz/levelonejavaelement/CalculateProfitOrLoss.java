//Create a program to calculate the profit and loss in number and percentage based on the cost price of INR 129 and the selling price of INR 191.
//Hint =>
//Use a single print statement to display multiline text and variables.
//        Profit = selling price - cost price
//Profit Percentage = profit / cost price * 100


package com.bridgelabz.levelonejavaelement;

public class CalculateProfitOrLoss {
    public static void main(String[] args) {
        // create a variable cost price and selling price
        int costPrice = 129;
        int sellingPrice = 191;
        // formula for find profit
        int profit = sellingPrice - costPrice;
        System.out.println("profit : "+profit);
        // formula for find profit percentage
        double profitPercentage = ((double) profit/costPrice)*100.0;
        System.out.println("profit in Number "+profit+" and profit in percentage : "+profitPercentage);
    }
}
