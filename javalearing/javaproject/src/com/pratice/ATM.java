package com.pratice;
import java.util.Scanner;
public class ATM {
    private static double balance = 10000.00; 
    private static final int PIN = 1234;       

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("welcome to andhra bank");
        System.out.println("Enter the four digith pin : ");
        
        int enteredPin = scanner.nextInt();
        
        if(enteredPin != PIN) {
        	System.out.println("Eneter the correct four digith pin");
        } else {
        	System.out.println("select the option ");
        }
        
    }
}