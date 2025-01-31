package com.bridgelabz.leveltwojavaelement;

public class TempertureConverterFahrenheitToCelsius {
    public static void main(String[] args) {
        // create a variable
        int tempInfarenheit = 20;
        // convert celsius to F
        double c = tempInfarenheit - (double) (32 * 5) /9;
        System.out.println("Convert fahrenheit to celsius is : "+c);
    }
}
