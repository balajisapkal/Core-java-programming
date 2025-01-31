package com.bridgelabz.leveltwojavacontrolflow;

import java.util.Scanner;

public class FindYoungestFriendAmongThree {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a age of Amar : ");
        int amarAge = scan.nextInt();
        System.out.println("Enter a age of Akabar :");
        int akabarAge = scan.nextInt();
        System.out.println("Enter a age of Anthony :");
        int anthonyAge = scan.nextInt();
        System.out.println("Enter a height of Amar : ");
        int amarHeight = scan.nextInt();
        System.out.println("Enter a height of Akabar : ");
        int akabarHeight = scan.nextInt();
        System.out.println("Enter a height of Anthony : ");
        int anthonyHeight = scan.nextInt();
        // find the youngest person from three
        String youngestFriend = akabarAge < amarAge ? (akabarAge < anthonyAge ? "Akabar": "Anthony") : (amarAge < anthonyAge ? "Amar" : "Anthony");
        System.out.println("Youngest friend from three of them is : "+youngestFriend);
        // find the tallest person from three
        String tallestFriend = akabarHeight > amarHeight ? (akabarHeight > anthonyHeight ? "Akabar":"Anthony") : (amarHeight > anthonyHeight ? "Amar":"Anthony");
        System.out.println("Tallest person from three is "+tallestFriend);
    }
}
