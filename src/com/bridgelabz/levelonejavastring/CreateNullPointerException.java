package com.bridgelabz.levelonejavastring;

public class CreateNullPointerException {
    public static void createException()
    {
        String str = null;
        System.out.println(str.length());
    }
    public static void main(String[] args) {
        try{
           createException();
        } catch (Exception e) {
            System.out.println("null pointer exception handle");
        }
    }
}
